class Library {

    static class Book {
        String title;
        String author;

        Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        void display() {
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
        }
    }
}

public class LibraryBookDemo {
    public static void main(String[] args) {

        Library.Book b =
                new Library.Book("Java Basics", "James");

        b.display();
    }
}