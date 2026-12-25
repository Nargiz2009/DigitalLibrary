import java.util.ArrayList;

public class Library {
    private String name;
    private String address;
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryUser> users = new ArrayList<>();

    public Library(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addBook(Book book) { books.add(book); }
    public void registerUser(LibraryUser user) { users.add(user); }

    public Book findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public boolean lendBook(String title, LibraryUser user) {
        Book book = findBookByTitle(title);
        if (book == null) {
            System.out.println("Книга не найдена: " + title);
            return false;
        }
        return user.borrowBook(book);
    }

    public void printAllBooks() {
        System.out.println("Книги в библиотеке " + name + ":");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    @Override
    public String toString() {
        return name + ", " + address + ", книг: " + books.size()
                + ", читателей: " + users.size();
    }
}