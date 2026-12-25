import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class LibraryUser {
    private final String userId;
    private final String name;
    private final List<LibraryItem> borrowed = new ArrayList<>();

    public LibraryUser(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() { return userId; }
    public abstract int getBorrowLimit();

    public boolean borrow(LibraryItem item) {
        if (!item.isAvailable() || borrowed.size() >= getBorrowLimit()) return false;
        borrowed.add(item);
        item.setAvailable(false);
        return true;
    }

    public boolean giveBack(LibraryItem item) {
        if (!borrowed.remove(item)) return false;
        item.setAvailable(true);
        return true;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + name + ", borrowed: "
                + borrowed.size() + "/" + getBorrowLimit();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return userId.equals(((LibraryUser) o).userId);
    }

    @Override
    public int hashCode() { return Objects.hash(userId); }
}
