import java.util.ArrayList;
public class Member19 {
    private String id;
    private String name;
    private ArrayList<Book19> borrowedBooks;

    public Member19(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public void borrow(Book19 book) {
        if (book.isAvailable()) {
            book.borrowBook();
            borrowedBooks.add(book);
        } else {
            System.out.println("Sorry, " + book.getDetails() + " is not available.");
        }
    }

    public void returnBook(Book19 book) {
        if (borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
        } else {
            System.out.println("This member didn't borrow " + book.getDetails());
        }
    }

    public void listBorrowedBooks() {
        System.out.println(name + " borrowed books:");
        for (Book19 book : borrowedBooks) {
            System.out.println("- " + book.getDetails());
        }
    }
}
