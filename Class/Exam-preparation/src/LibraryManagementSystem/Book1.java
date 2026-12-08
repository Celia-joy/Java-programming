package LibraryManagementSystem;
import java.util.Comparator;


class Book1 implements Comparable<Book1> {
    private int bookId;
    private String title;
    private String author;
    private int yearPublished;

    public Book1 (int bookId, String title, String author, int yearPublished){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
    }

    public int getBookId(){
        return bookId;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public int getYearPublished(){
        return yearPublished;
    }

    Comparator<Book1> byTitle  = Comparator.comparing(Book1 :: getTitle);
    Comparator<Book1> byAuthor = Comparator.comparing(Book1 :: getAuthor);
    Comparator<Book1> byYearPublished = Comparator.comparing(Book1 :: getYearPublished);

    @Override
    public int compareTo(Book1 other){
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString(){
        return "Book ID: " + bookId +
                ", Title: " + title +
                ", Author: " + author +
                ", Year: " + yearPublished;
    }

}

