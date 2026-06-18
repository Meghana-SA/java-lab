class Mobile {
    String model;
    double price;

    // Constructor to set initial values
    Mobile(String model, double price) {
        this.model = model;
        this.price = price;
    }
}

public class DiscountManager {

    // Method that accepts a Mobile object and updates its price
    static void applyDiscount(Mobile phone, double discountPercent) {
        System.out.println("Applying " + discountPercent + "% discount...");
        double discountAmount = phone.price * (discountPercent / 100);
        phone.price = phone.price - discountAmount;
    }

    public static void main(String[] args) {
        // 1. Create a Mobile object
        Mobile myPhone = new Mobile("Galaxy S24", 70000.0);
        
        System.out.println("Original Price: " + myPhone.price);

        // 2. Pass the object to the method to apply a 15% discount
        applyDiscount(myPhone, 15.0);

        // 3. The price is now updated in the original object
        System.out.println("Price after Discount: " + myPhone.price);
    }
}