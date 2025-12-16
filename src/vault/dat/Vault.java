package vault.dat;

import exception.WeakPasswordException;

public abstract class Vault {
    public abstract void addEntry(PasswordEntry e) throws WeakPasswordException;
    public abstract PasswordEntry getEntry(String service);
    public abstract void deleteEntry(String service);
    public abstract void export();
}
