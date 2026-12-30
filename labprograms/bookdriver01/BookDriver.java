package labprograms.bookdriver01;

class Book {
    // Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // 2. Parameterized Constructor
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // 3. Overloaded Constructor
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    // 4. Overloaded Constructor
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    // Display method
    void display() {
        System.out.println("Book ID   : " + bookId);
        System.out.println("Book Name : " + bookName);
        System.out.println("Author    : " + author);
        System.out.println("Price     : " + price);
        System.out.println("------------------------------");
    }
}

public class BookDriver {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book(102, "Java Programming", "James Gosling", 650.50);
        Book b3 = new Book(103, "Python Programming");
        Book b4 = new Book(105, "Effective Java", "Joshua Bloch");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
