package vault.dat;

import cipher.Cipher;
import util.AuditLogger;
import exception.WeakPasswordException;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileVault extends Vault {

    private Map<String, PasswordEntry> data;
    private final String file;
    private final Cipher cipher;

    public FileVault(String file, Cipher cipher) {
        this.file = file;
        this.cipher = cipher;
        this.data = load();
    }

    @Override
    public void addEntry(PasswordEntry e) throws WeakPasswordException {
        if (!e.isStrong())
            throw new WeakPasswordException("Weak password!");

        data.put(e.getService(), e);
        save();
        AuditLogger.log("Added " + e.getService());
    }

    @Override
    public PasswordEntry getEntry(String service) {
        return data.get(service);
    }

    @Override
    public void deleteEntry(String service) {
        data.remove(service);
        save();
        AuditLogger.log("Deleted " + service);
    }

    @Override
    public void export() {
        data.forEach((k, v) -> System.out.println(v));
    }

    @SuppressWarnings("unchecked")
    private Map<String, PasswordEntry> load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(file))) {
            String decrypted = cipher.decrypt((String) ois.readObject());
            return (Map<String, PasswordEntry>) new ObjectInputStream(
                    new ByteArrayInputStream(decrypted.getBytes())
            ).readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }

    private void save() {
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            new ObjectOutputStream(bos).writeObject(data);
            String encrypted = cipher.encrypt(bos.toString());

            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream(file));
            oos.writeObject(encrypted);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
