class Book {
    private int bookId;
    private String title;
    private String author;
    private double price;
    private static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title
                + ", Author: " + author + ", Price: Rs. " + price);
    }

    boolean search(int id) {
        return bookId == id;
    }

    boolean search(String name) {
        return title.equalsIgnoreCase(name);
    }

    Book costlier(Book other) {
        return this.price >= other.price ? this : other;
    }

    static int getTotalBooks() {
        return totalBooks;
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book[] books = {
            new Book(101, "Java Complete Reference", "Herbert Schildt", 850),
            new Book(102, "Programming in Java", "E. Balagurusamy", 520),
            new Book(103, "Intro to Java", "Y. Daniel Liang", 950)
        };

        System.out.println("--- All Books ---");
        for (Book b : books) b.display();

        System.out.println("\n--- Search by ID 102 ---");
        for (Book b : books) if (b.search(102)) b.display();

        System.out.println("\n--- Search by Title 'Intro to Java' ---");
        for (Book b : books) if (b.search("Intro to Java")) b.display();

        System.out.println("\n--- Costlier of Book 1 and Book 2 ---");
        books[0].costlier(books[1]).display();

        System.out.println("\nTotal books created: " + Book.getTotalBooks());
    }
}
