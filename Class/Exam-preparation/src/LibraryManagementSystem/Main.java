package LibraryManagementSystem;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;

public class Main {
    public static void main (String[] args){
        ArrayList<Book1> books = new ArrayList<>();

        books.add(new Book1(101, "Physics", "Celia", 2026));
        books.add(new Book1(102, "Maths", "Joy", 2025));
        books.add(new Book1(103, "Java", "Jenny", 2024));
        books.add(new Book1(104, "DSA", "Eunice", 2023));


        System.out.println(books);
        Collections.sort(books);

        Comparator<Book1> byTitle = Comparator.comparing(Book1 :: getTitle);
        Comparator<Book1> byAuthor = Comparator.comparing(Book1 :: getAuthor);
        Comparator<Book1> byYearPublished = Comparator.comparingInt(Book1 :: getYearPublished);

        books.sort(byAuthor);
        books.sort(byTitle);
        books.sort(byYearPublished);
        books.sort(byYearPublished.reversed());

    }
}