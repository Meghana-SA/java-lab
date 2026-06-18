public class LAB3_3 {

    String title;
    int pages;

    void displayBook() {
        System.out.println("Book Title: " + title);
        System.out.println("Pages: " + pages);
        System.out.println();
    }

    public static void main(String[] args) {

        LAB3_3 b1 = new LAB3_3();
        LAB3_3 b2 = new LAB3_3();
        LAB3_3 b3 = new LAB3_3();

        b1.title = "Beyond the Story";
        b1.pages = 300;

        b2.title = "The House Maid";
        b2.pages = 250;

        b3.title = "How to Kill your Family";
        b3.pages = 400;

        b1.displayBook();
        b2.displayBook();
        b3.displayBook();
    }
}
