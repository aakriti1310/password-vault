package cipher;

public class XorCipher implements Cipher {

    private static final String SALT = "X0R@123";

    public String encrypt(String data) {
        return xor(data);
    }

    public String decrypt(String data) {
        return xor(data);
    }

    private String xor(String in) {
        char[] a = in.toCharArray();
        char[] s = SALT.toCharArray();
        for (int i = 0; i < a.length; i++)
            a[i] ^= s[i % s.length];
        return new String(a);
    }
}
