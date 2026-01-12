
import java.util.ArrayList;
import java.util.Scanner;

class Medicine {
    int id;
    String name;
    int quantity;
    double price;

    Medicine(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

public class MedicalStoreManagement {

    static ArrayList<Medicine> medicines = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Medical Store Management System ---");
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Medicine");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addMedicine();
                case 2 -> viewMedicines();
                case 3 -> searchMedicine();
                case 4 -> updateStock();
                case 5 -> deleteMedicine();
                case 6 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void addMedicine() {
        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Medicine Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        medicines.add(new Medicine(id, name, qty, price));
        System.out.println("Medicine added successfully!");
    }

    static void viewMedicines() {
        if (medicines.isEmpty()) {
            System.out.println("No medicines available.");
            return;
        }

        System.out.println("\nID\tName\t\tQty\tPrice");
        for (Medicine m : medicines) {
            System.out.println(m.id + "\t" + m.name + "\t\t" + m.quantity + "\t" + m.price);
        }
    }

    static void searchMedicine() {
        System.out.print("Enter Medicine ID to search: ");
        int id = sc.nextInt();

        for (Medicine m : medicines) {
            if (m.id == id) {
                System.out.println("Medicine Found:");
                System.out.println("Name: " + m.name);
                System.out.println("Quantity: " + m.quantity);
                System.out.println("Price: " + m.price);
                return;
            }
        }
        System.out.println("Medicine not found!");
    }

    static void updateStock() {
        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();

        for (Medicine m : medicines) {
            if (m.id == id) {
                System.out.print("Enter new quantity: ");
                m.quantity = sc.nextInt();
                System.out.println("Stock updated successfully!");
                return;
            }
        }
        System.out.println("Medicine not found!");
    }

    static void deleteMedicine() {
        System.out.print("Enter Medicine ID to delete: ");
        int id = sc.nextInt();

        for (Medicine m : medicines) {
            if (m.id == id) {
                medicines.remove(m);
                System.out.println("Medicine deleted successfully!");
                return;
            }
        }
        System.out.println("Medicine not found!");
    }
}
