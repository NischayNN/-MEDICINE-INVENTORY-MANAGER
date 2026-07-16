public class Medicine {

    int medicineId;
    String medicineName;
    String companyName;
    String category;
    double price;
    int quantity;
    String expiryDate;

    public Medicine(int medicineId,
                    String medicineName,
                    String companyName,
                    String category,
                    double price,
                    int quantity,
                    String expiryDate) {

        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.companyName = companyName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public void displayMedicine() {

        System.out.println("----------------------------------------");
        System.out.println("Medicine ID   : " + medicineId);
        System.out.println("Medicine Name : " + medicineName);
        System.out.println("Company       : " + companyName);
        System.out.println("Category      : " + category);
        System.out.println("Price         : ₹" + price);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Expiry Date   : " + expiryDate);
        System.out.println("----------------------------------------");
    }
}