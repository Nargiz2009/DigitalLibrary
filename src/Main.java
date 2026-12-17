
    public static void main(String[] args) {
        // Создаём книги
        Book b1 = new Book("Clean Code", "Robert Martin", 2008, "978-0132350884");
        Book b2 = new Book("Effective Java", "Joshua Bloch", 2018, "978-0134685991");
        Book b3 = new Book("Clean Code", "Robert Martin", 2008, "978-0132350884");
        Book b4 = new Book(); // пустой конструктор
        b4.setTitle("Head First Java");
        b4.setAuthor("Kathy Sierra");
        b4.setYear(2005);
        b4.setIsbn("978-0596009205");

        // Создаём пользователей
        LibraryUser u1 = new LibraryUser("Aidar", 1);
        LibraryUser u2 = new LibraryUser("Aruzhan", 2);

        // Создаём библиотеку
        Library library = new Library("Central Digital Library", "Astana");
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b4);
        library.registerUser(u1);
        library.registerUser(u2);

        // Вывод в консоль
        System.out.println(library);
        library.printAllBooks();
        System.out.println(u1);
        System.out.println(u2);

        // Работа с объектами
        System.out.println("\n--- Выдача книг ---");
        library.lendBook("Clean Code", u1);
        library.lendBook("Effective Java", u1);
        library.lendBook("Clean Code", u2); // уже занята
        library.lendBook("Unknown Book", u2); // не найдена

        System.out.println(u1);
        System.out.println(u2);

        // Сравнение объектов
        System.out.println("\n--- Сравнение ---");
        System.out.println("b1 equals b3 (одинаковый ISBN): " + b1.equals(b3));
        System.out.println("b1 equals b2: " + b1.equals(b2));
        System.out.println("b2 новее b1: " + b2.isNewerThan(b1));
        System.out.println("b4 новее b1: " + b4.isNewerThan(b1));
        System.out.println("u1 взял больше книг, чем u2: " + u1.hasMoreBooksThan(u2));

        // Возврат книги
        System.out.println("\n--- Возврат ---");
        u1.returnBook(b1);
        System.out.println(u1);
        library.printAllBooks();
    }
