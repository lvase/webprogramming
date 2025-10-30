package mk.ukim.finki.wp.lab.Repository.impl;

import mk.ukim.finki.wp.lab.Repository.BookReservationRepository;
import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBookReservationRepository implements BookReservationRepository {
    @Override
    public BookReservation save(BookReservation bookReservation) {
        DataHolder.bookReservations.removeIf(br -> br.getBookTitle().equals(bookReservation.getBookTitle()));
        DataHolder.bookReservations.add(bookReservation);
        return bookReservation;
    }
}
