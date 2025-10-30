package mk.ukim.finki.wp.lab.Repository;

import mk.ukim.finki.wp.lab.model.BookReservation;

public interface BookReservationRepository {
    BookReservation save(BookReservation bookReservation);
}
