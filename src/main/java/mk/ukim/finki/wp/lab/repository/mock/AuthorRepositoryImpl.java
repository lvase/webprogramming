package mk.ukim.finki.wp.lab.repository.mock;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class AuthorRepositoryImpl {

    public List<Author> findAll() {
        return DataHolder.authors;
    }

    public Author findById(Long id) {
        return DataHolder.authors.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

}