package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Book;

import java.util.List;

public interface BookService {
    List<Book> listAll();
    List<Book> searchBooks(String text, double rating);
    Book add(String title, String genre, Double averageRating, Long authorId);
    void delete(Long id);
    Book findById(Long id);
    Book update(Long id, String title, String genre, Double averageRating, Long authorId);
    List<Book> findAllByAuthor_Id(Long id);
}
