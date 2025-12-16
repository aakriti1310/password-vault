package app;

import util.VaultFactor;
import util.VaultFactory;
import vault.dat.Vault;
import vault.dat.PasswordEntry;
import exception.WeakPasswordException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    	
        Vault vault = VaultFactory.createVault("vault.dat");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.Retrieve  3.Delete  4.Export  5.Exit");
            System.out.print("Choice: ");
            String ch = sc.nextLine();

            try {
                switch (ch) {
                    case "1":
                        System.out.print("Service: ");
                        String s = sc.nextLine();
                        System.out.print("Password: ");
                        String p = sc.nextLine();
                        vault.addEntry(new PasswordEntry(s, p));
                        break;

                    case "2":
                        System.out.print("Service: ");
                        System.out.println(vault.getEntry(sc.nextLine()));
                        break;

                    case "3":
                        System.out.print("Service: ");
                        vault.deleteEntry(sc.nextLine());
                        break;

                    case "4":
                        vault.export();
                        break;

                    case "5":
                        return;
                }
            } catch (WeakPasswordException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
