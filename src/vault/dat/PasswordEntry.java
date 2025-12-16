package vault.dat;

import java.io.Serializable;

public class PasswordEntry implements Serializable {

    private String service;
    private String password;

    public PasswordEntry(String s, String p) {
        service = s;
        password = p;
    }

    public String getService() {
        return service;
    }

    public boolean isStrong() {
        return password.matches("(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%!]).{8,}");
    }

    public String toString() {
        return service + " = " + password;
    }

	public String getUsername() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}
}
