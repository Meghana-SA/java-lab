public class LAB3_2 {

    String brand;
    int price;

    void showDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {

        LAB3_2 c1 = new LAB3_2();
        LAB3_2 c2 = new LAB3_2();
        LAB3_2 c3 = new LAB3_2();

        c1.brand = "Tesla Cyber Truck";
        c1.price = 1500000;

        c2.brand = "Ferrari";
        c2.price = 1200000;

        c3.brand = "Lamborghini Aventador";
        c3.price = 1400000;

        c1.showDetails();
        c2.showDetails();
        c3.showDetails();
    }
}
