package labprograms.bookdriver01;

class Book {
    //Instance variables

    int bookId;
    String bookName;
    String author;
    double price;

    //1.Default Constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;

    }

    //2.parameterized Constructor
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    //3.Overloaded Constructor
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = price;
    }
    //4.Overloaded Constructor
    Book(int bookId, String bookName,String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }
    //Display method
    void dispaly(){
        System.out.println("Book ID :" + bookId);
        System.out.println("Book Name :" + bookName);
        System.out.println("Author :" + author);
        System.out.println("Price :" + price);
        System.out.println("------------------------------");
    }
}

public class BookDriver {
    public static void main(String[] args) {
        Book b1= new Book();
        Book b2= new Book(102,"Java programming","James Gosling",650.50);
        Book b3=new Book(103,"Python Programming");
        Book b4= new Book(105,"Effective Java","Joshua Bloch");

        b1.dispaly();
        b2.dispaly();
        b3.dispaly();
        b4.dispaly();

    }
}