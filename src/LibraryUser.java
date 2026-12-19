
import java.util.ArrayList;

public class LibraryUser {
    private String name;
    private int userId;
    private int maxBooks;
    private ArrayList<Book> borrowedBooks;

    public LibraryUser() {
        this.maxBooks = 3;
        this.borrowedBooks = new ArrayList<>();
    }

    public LibraryUser(String name, int userId) {
        this.name = name;
        this.userId = userId;
        this.maxBooks = 3;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() { return name; }
    public int getUserId() { return userId; }
    public int getMaxBooks() { return maxBooks; }
    public ArrayList<Book> getBorrowedBooks() { return borrowedBooks; }

    public void setName(String name) { this.name = name; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setMaxBooks(int maxBooks) { this.maxBooks = maxBooks; }

    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() >= maxBooks) {
            System.out.println(name + " достиг лимита книг.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Книга \"" + book.getTitle() + "\" уже занята.");
            return false;
        }
        book.setAvailable(false);
        borrowedBooks.add(book);
        return true;
    }

    public boolean returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.setAvailable(true);
            return true;
        }
        return false;
    }

    public boolean hasMoreBooksThan(LibraryUser other) {
        return this.borrowedBooks.size() > other.borrowedBooks.size();
    }

    @Override
    public String toString() {
        return "LibraryUser{name='" + name + "', id=" + userId
                + ", borrowed=" + borrowedBooks.size() + "/" + maxBooks + "}";
    }
}