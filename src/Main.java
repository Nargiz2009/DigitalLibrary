public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Clean Code", "Robert Martin", 2008, "978-0132350884");
        Book b2 = new Book("Effective Java", "Joshua Bloch", 2018, "978-0134685991");
        Book b3 = new Book("Clean Code", "Robert Martin", 2008, "978-0132350884");
        Book b4 = new Book();
        b4.setTitle("Head First Java");
        b4.setAuthor("Kathy Sierra");
        b4.setYear(2005);
        b4.setIsbn("978-0596009205");

        LibraryUser u1 = new LibraryUser("Aidar", 1);
        LibraryUser u2 = new LibraryUser("Aruzhan", 2);

        Library library = new Library("Central Digital Library", "Almaty");
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b4);
        library.registerUser(u1);
        library.registerUser(u2);

        library.printAllBooks();
        library.lendBook("Clean Code", u1);
        library.lendBook("Clean Code", u2);
        library.lendBook("Java Basics", u2);
        u1.returnBook(b1);
        library.lendBook("Clean Code", u2);

        System.out.println("b1 equals b3: " + b1.equals(b3));
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(library);
    }
}