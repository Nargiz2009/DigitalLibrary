

public class Book {
    private String title;
    private String author;
    private int year;
    private String isbn;
    private boolean available;

    // Пустой конструктор
    public Book() {
        this.available = true;
    }

    // Конструктор с параметрами
    public Book(String title, String author, int year, String isbn) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.available = true;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return available; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setAvailable(boolean available) { this.available = available; }

    // Метод: сравнить по году (какая книга новее)
    public boolean isNewerThan(Book other) {
        return this.year > other.year;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book other = (Book) obj;
        return isbn != null && isbn.equals(other.isbn);
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', year=" + year
                + ", isbn='" + isbn + "', available=" + available + "}";
    }
}
