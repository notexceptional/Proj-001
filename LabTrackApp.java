import auth.AuthService;
import auth.Role;
import auth.User;
import inventory.InventoryService;

import java.util.Scanner;

public class LabTrackApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        AuthService auth = new AuthService();

        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        User user = auth.login(u, p);

        if (user == null) {
            System.out.println("Login failed");
            return;
        }

        if (user.getRole() == Role.TECHNICIAN) {
            technicianMenu();
        }
    }

    static void technicianMenu() {

        InventoryService inv = new InventoryService();

        while (true) {
            System.out.println("\n--- TECHNICIAN MENU ---");
            System.out.println("1. Add Item");
            System.out.println("2. View Inventory");
            System.out.println("0. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 0) break;

            switch (ch) {
                case 1:
                    System.out.print("Item Name: ");
                    String name = sc.nextLine();

                    System.out.print("Quantity: ");
                    int q = sc.nextInt();
                    sc.nextLine();

                    inv.addItem(name, q);
                    break;

                case 2:
                    inv.viewInventory();
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
