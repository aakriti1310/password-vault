package util;

import cipher.Cipher;
import cipher.XorCipher;
import vault.dat.FileVault;
import vault.dat.Vault;

public class VaultFactory {

    public static Vault createVault(String file) {
        Cipher cipher = new XorCipher();
        return new FileVault(file, cipher);
    }
}
