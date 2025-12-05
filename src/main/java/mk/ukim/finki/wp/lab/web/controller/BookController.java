package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.AuthorService;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String getBooksPage(
            @RequestParam(required = false) String filterAuthorId,
            @RequestParam(required = false) String error,
            Model model) {

        if (error != null) {
            model.addAttribute("error", error);
        }
        List<Book> books;


        long authorId = -1L;

        try {
            authorId = Long.parseLong(filterAuthorId);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        if (authorId != -1)
        {
            books = bookService.findAllByAuthor_Id(authorId);
        }
        else {
            books = bookService.listAll();
        }

        model.addAttribute("books", books);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("filteredId", authorId);
        return "listBooks";
    }

    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam(required = false) String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {

        bookService.add(title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @PostMapping("/edit/{bookId}")
    public String editBook(@PathVariable Long bookId,
                           @RequestParam String title,
                           @RequestParam(required = false) String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        bookService.update(bookId, title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }

    @GetMapping("/book-form")
    public String getAddBookPage(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }

    @GetMapping("/book-form/{bookId}")
    public String getEditBookForm(@PathVariable Long bookId, Model model) {
        if(bookId == null)  {
            return "redirect:/books?error=BookNotFound";
        }
        Book book = bookService.findById(bookId);
        model.addAttribute("bookId", bookId);
        model.addAttribute("title", book.getTitle());
        model.addAttribute("genre", book.getGenre());
        model.addAttribute("averageRating", book.getAverageRating());
        Author author = book.getAuthor();
        model.addAttribute("authorId", author != null ? author.getId() : -1);
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }
}
