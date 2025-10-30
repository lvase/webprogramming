package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {

    public static List<Book> books = null;
    public static List<BookReservation> bookReservations = null;

    @PostConstruct
    public void init() {
        books = new ArrayList<Book>();
        bookReservations = new ArrayList<>();
        books.add(new Book("The Silent Voyage", "Adventure", 4.2));
        books.add(new Book("Shadows of Tomorrow", "Science Fiction", 3.8));
        books.add(new Book("Whispers in the Library", "Mystery", 4.5));
        books.add(new Book("The Art of Falling Stars", "Romance", 4.0));
        books.add(new Book("Echoes of the Forgotten", "Fantasy", 4.6));
        books.add(new Book("Through Glass and Fire", "Thriller", 3.9));
        books.add(new Book("Fragments of a Dream", "Drama", 4.1));
        books.add(new Book("The Algorithm of Fate", "Cyberpunk", 4.3));
        books.add(new Book("Voices Beneath the Waves", "Horror", 3.7));
        books.add(new Book("Chronicles of the Last Dawn", "Epic Fantasy", 4.8));
    }


}
