
import java.util.ArrayList;

public class Library {
    private String name;
    private String address;
    private ArrayList<Book> books;
    private ArrayList<LibraryUser> users;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public Library(String name, String address) {
        this.name = name;
        this.address = address;
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    // Getters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public ArrayList<Book> getBooks() { return books; }
    public ArrayList<LibraryUser> getUsers() { return users; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }

    public void addBook(Book book) { books.add(book); }
    public void registerUser(LibraryUser user) { users.add(user); }

    // Поиск книги по названию
    public Book findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    // Выдать книгу пользователю
    public boolean lendBook(String title, LibraryUser user) {
        Book book = findBookByTitle(title);
        if (book == null) {
            System.out.println("Книга не найдена: " + title);
            return false;
        }
        return user.borrowBook(book);
    }

    public void printAllBooks() {
        System.out.println("Книги в библиотеке \"" + name + "\":");
        for (Book b : books) {
            System.out.println("  " + b);
        }
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "', address='" + address
                + "', books=" + books.size() + ", users=" + users.size() + "}";
    }
}