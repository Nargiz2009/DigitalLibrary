public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book book = new Book("B1", "Java Basics", 2020, "Smith");
        library.addItem(book);
        library.addItem(new Magazine("M1", "Science Today", 2025, 4));
        library.addItem(new Book("B2", "Algorithms", 2018, "Lee"));

        LibraryUser user = new Student("U1", "Aliya");
        System.out.println("Borrowed: " + user.borrow(book));
        System.out.println(user);

        System.out.println("--- Search 'java' ---");
        library.searchByTitle("java").forEach(System.out::println);
        System.out.println("--- Available ---");
        library.filterAvailable().forEach(System.out::println);
        System.out.println("--- Sorted by title ---");
        library.sortByTitle().forEach(System.out::println);
        System.out.println("--- Sorted by year ---");
        library.sortByYear().forEach(System.out::println);
    }
}
