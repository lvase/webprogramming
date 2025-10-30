package mk.ukim.finki.wp.lab.services;

import mk.ukim.finki.wp.lab.model.Book;

import java.util.List;

public interface BookService {

    List<Book> listAll();
    List<Book> searchBooks(String text, Double rating);

}
