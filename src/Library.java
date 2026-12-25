import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Library {
    private final List<LibraryItem> items = new ArrayList<>();

    public void addItem(LibraryItem item) {
        if (!items.contains(item)) items.add(item); // contains uses equals
    }

    public List<LibraryItem> getAll() { return new ArrayList<>(items); }

    public List<LibraryItem> searchByTitle(String text) {
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem i : items) {
            if (i.getTitle().toLowerCase().contains(text.toLowerCase())) result.add(i);
        }
        return result;
    }

    public List<LibraryItem> filterAvailable() {
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem i : items) {
            if (i.isAvailable()) result.add(i);
        }
        return result;
    }

    public List<LibraryItem> sortByTitle() {
        List<LibraryItem> result = getAll();
        result.sort(Comparator.comparing(LibraryItem::getTitle));
        return result;
    }

    public List<LibraryItem> sortByYear() {
        List<LibraryItem> result = getAll();
        result.sort(Comparator.comparingInt(LibraryItem::getYear));
        return result;
    }
}
