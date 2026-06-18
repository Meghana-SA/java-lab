class Book {
    String title;
    String status; // e.g., "Available" or "Borrowed"

    // Constructor to initialize the book
    Book(String title, String status) {
        this.title = title;
        this.status = status;
    }
}

public class LibrarySystem {

    // This method takes a Book object, modifies its status, and returns it
    static Book modifyBookStatus(Book b) {
        System.out.println("--- Modifying Book Status in Library ---");
        b.status = "Borrowed"; 
        return b; // Returning the modified object
    }

    public static void main(String[] args) {
        // 1. Create a Book object
        Book myBook = new Book("Java Programming", "Available");
        System.out.println("Before Modification: " + myBook.title + " is " + myBook.status);

        // 2. Pass the object to the method and receive the returned object
        myBook = modifyBookStatus(myBook);

        // 3. Display the updated information
        System.out.println("After Modification:  " + myBook.title + " is " + myBook.status);
    }
}