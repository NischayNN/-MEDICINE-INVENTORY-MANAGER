import java.util.ArrayList;
import java.util.Scanner;

public class InventoryManager {

    ArrayList<Medicine> medicines = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    int nextMedicineId = 1001;

    // Add Medicine
    public void addMedicine() {

        System.out.println("\n===== ADD MEDICINE =====");

        System.out.print("Enter Medicine Name: ");
        String medicineName = sc.nextLine();

        System.out.print("Enter Company Name: ");
        String companyName = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ₹");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Expiry Date (DD-MM-YYYY): ");
        String expiryDate = sc.nextLine();

        Medicine medicine = new Medicine(
                nextMedicineId,
                medicineName,
                companyName,
                category,
                price,
                quantity,
                expiryDate
        );

        medicines.add(medicine);

        System.out.println("\nMedicine Added Successfully!");
        System.out.println("Medicine ID : " + nextMedicineId);

        nextMedicineId++;
    }

    // View Medicines
    public void viewMedicines() {

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        System.out.println("\n========== ALL MEDICINES ==========");

        for (Medicine m : medicines) {

            m.displayMedicine();
        }
    }

    // Search Medicine
    public void searchMedicine() {

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        System.out.print("\nEnter Medicine ID: ");

        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Medicine m : medicines) {

            if (m.medicineId == id) {

                m.displayMedicine();
                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("\nMedicine Not Found.");
        }
    }

    // Update Stock
    public void updateStock() {

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        System.out.print("\nEnter Medicine ID: ");

        int id = sc.nextInt();

        boolean found = false;

        for (Medicine m : medicines) {

            if (m.medicineId == id) {

                System.out.print("Enter New Quantity: ");
                m.quantity = sc.nextInt();

                System.out.println("\nStock Updated Successfully!");

                found = true;
                break;
            }
        }

        sc.nextLine();

        if (!found) {

            System.out.println("\nMedicine Not Found.");
        }
    }

    // Delete Medicine
    public void deleteMedicine() {

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        System.out.print("\nEnter Medicine ID: ");

        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (int i = 0; i < medicines.size(); i++) {

            if (medicines.get(i).medicineId == id) {

                medicines.remove(i);

                System.out.println("\nMedicine Deleted Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("\nMedicine Not Found.");
        }
    }

    // Low Stock Alert
    public void lowStockAlert() {

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        boolean found = false;

        System.out.println("\n====== LOW STOCK MEDICINES ======");

        for (Medicine m : medicines) {

            if (m.quantity < 10) {

                m.displayMedicine();
                found = true;
            }
        }

        if (!found) {

            System.out.println("No Low Stock Medicines.");
        }
    }

    // Total Inventory Value
    public void totalInventoryValue() {

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        double total = 0;

        for (Medicine m : medicines) {

            total += m.price * m.quantity;
        }

        System.out.println("\n=================================");
        System.out.printf("Total Inventory Value : ₹%.2f%n", total);
        System.out.println("=================================");
    }
}