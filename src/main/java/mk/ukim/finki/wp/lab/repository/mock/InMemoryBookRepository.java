package mk.ukim.finki.wp.lab.repository.mock;

import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;

import java.util.List;

public interface InMemoryBookRepository {
    List<Book> findAll();
    List<Book> searchBooks(String text, double rating);

    Book add(String title, String genre, Double averageRating, Author author);
    void delete(Long id);
    Book update(Long id, String title, String genre, Double averageRating, Author author);
    Book findById(Long id);
}
