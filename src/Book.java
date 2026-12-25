public class Book extends LibraryItem {
    private final String author;

    public Book(String id, String title, int year, String author) {
        super(id, title, year);
        this.author = author;
    }

    @Override
    public int getLoanDays() { return 14; }

    @Override
    public String toString() { return super.toString() + ", author: " + author; }
}
