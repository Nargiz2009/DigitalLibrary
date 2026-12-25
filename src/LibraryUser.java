import java.util.ArrayList;

public class LibraryUser {
    private String name;
    private int userId;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public LibraryUser(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public String getName() { return name; }
    public int getUserId() { return userId; }

    public boolean borrowBook(Book book) {
        if (!book.isAvailable()) {
            System.out.println("Книга уже выдана: " + book.getTitle());
            return false;
        }
        book.setAvailable(false);
        borrowedBooks.add(book);
        System.out.println(name + " взял(а) книгу: " + book.getTitle());
        return true;
    }

    public boolean returnBook(Book book) {
        if (!borrowedBooks.remove(book)) {
            return false;
        }
        book.setAvailable(true);
        System.out.println(name + " вернул(а) книгу: " + book.getTitle());
        return true;
    }

    @Override
    public String toString() {
        return name + " (ID " + userId + "), книг на руках: " + borrowedBooks.size();
    }
}