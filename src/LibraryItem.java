import java.util.Objects;

public abstract class LibraryItem {
    private final String id;
    private final String title;
    private final int year;
    private boolean available = true;

    public LibraryItem(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public abstract int getLoanDays();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [" + id + "] " + title + " (" + year + "), "
                + (available ? "available" : "borrowed") + ", " + getLoanDays() + " days";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id.equals(((LibraryItem) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
