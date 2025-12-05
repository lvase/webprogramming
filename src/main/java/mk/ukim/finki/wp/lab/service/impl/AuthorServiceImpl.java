package mk.ukim.finki.wp.lab.service.impl;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.repository.jpa.AuthorRepository;
import mk.ukim.finki.wp.lab.repository.mock.AuthorRepositoryImpl;
import mk.ukim.finki.wp.lab.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;

    public static List<Author> authors = new ArrayList<>();
    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @PostConstruct
    public void init() {
        if (authorRepository.findAll().isEmpty()) {
            authors.add(new Author("Haruki", "Murakami", "Japan",
                    "Haruki Murakami is a contemporary Japanese writer known for blending surrealism with themes of loneliness and modern alienation."));
            authors.add(new Author("Isabel", "Allende", "Chile",
                    "Isabel Allende is a Chilean author famous for her magical realist novels exploring love, politics, and family history."));
            authors.add(new Author("Chinua", "Achebe", "Nigeria",
                    "Chinua Achebe was a Nigerian novelist, poet, and critic, best known for his novel 'Things Fall Apart' which portrays pre-colonial African life."));

            authorRepository.saveAll(authors);
        }
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

}
