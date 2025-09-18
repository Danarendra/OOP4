import java.util.ArrayList;
public class Library19 {
    private String name;
    private ArrayList<Book19> books;
    private ArrayList<Member19> members;

    public Library19(String name) {
        this.name = name;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book19 book) {
        books.add(book);
    }

    public void registerMember(Member19 member) {
        members.add(member);
    }

    public void showBooks() {
        System.out.println("Books in " + name + ":");
        for (Book19 book : books) {
            System.out.println("- " + book.getDetails());
        }
    }

    public void showMembers() {
        System.out.println("Members of " + name + ":");
        for (Member19 member : members) {
            System.out.println("- " + member);
        }
    }
}
