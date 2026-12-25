public class Magazine extends LibraryItem {
    private final int issue;

    public Magazine(String id, String title, int year, int issue) {
        super(id, title, year);
        this.issue = issue;
    }

    @Override
    public int getLoanDays() { return 7; }

    @Override
    public String toString() { return super.toString() + ", issue: " + issue; }
}
