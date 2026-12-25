public class Student extends LibraryUser {
    public Student(String id, String name) { super(id, name); }

    @Override
    public int getBorrowLimit() { return 3; }
}
