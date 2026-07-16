import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryManager manager = new InventoryManager();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("    MEDICINE INVENTORY MANAGER");
            System.out.println("======================================");
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Medicine");
            System.out.println("6. Low Stock Alert");
            System.out.println("7. Total Inventory Value");
            System.out.println("8. Exit");

            System.out.print("\nEnter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    manager.addMedicine();
                    break;

                case 2:
                    manager.viewMedicines();
                    break;

                case 3:
                    manager.searchMedicine();
                    break;

                case 4:
                    manager.updateStock();
                    break;

                case 5:
                    manager.deleteMedicine();
                    break;

                case 6:
                    manager.lowStockAlert();
                    break;

                case 7:
                    manager.totalInventoryValue();
                    break;

                case 8:
                    System.out.println("\nThank You!");
                    System.out.println("Medicine Inventory Manager Closed Successfully.");
                    break;

                default:
                    System.out.println("\nInvalid Choice!");
            }

        } while(choice != 8);

        sc.close();
    }
}