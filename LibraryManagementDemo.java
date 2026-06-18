abstract class LibraryResource {
    abstract void issueItem();
    abstract void returnItem();
}

class BookResource extends LibraryResource {
    void issueItem() {
        System.out.println("Book Issued");
    }

    void returnItem() {
        System.out.println("Book Returned");
    }
}

class MagazineResource extends LibraryResource {
    void issueItem() {
        System.out.println("Magazine Issued");
    }

    void returnItem() {
        System.out.println("Magazine Returned");
    }
}

public class LibraryManagementDemo {
    public static void main(String[] args) {
        BookResource b = new BookResource();
        b.issueItem();
        b.returnItem();

        MagazineResource m = new MagazineResource();
        m.issueItem();
        m.returnItem();
    }
}
