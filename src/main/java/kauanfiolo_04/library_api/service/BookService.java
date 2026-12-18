package kauanfiolo_04.library_api.service;

import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.model.BookGenre;
import kauanfiolo_04.library_api.repository.BookRepository;
import kauanfiolo_04.library_api.repository.specs.BookSpecs;
import kauanfiolo_04.library_api.validator.BookValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static kauanfiolo_04.library_api.repository.specs.BookSpecs.*;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;
    private final BookValidator validator;

    public Book save(Book book) {
        validator.validate(book);
        return repository.save(book);
    }

    public Optional<Book> getById(UUID id) {
        return repository.findById(id);
    }

    public void delete(Book book) {
        repository.delete(book);
    }


    // isbn, title, author_name, genre, publish_year
    public List<Book> search(
        String isbn, String title, String authorName, BookGenre genre, Integer pubYear
    ) {
//        Specification<Book> specs = Specification
//            .where(BookSpecs.isbnEqual(isbn))
//            .and(BookSpecs.titleLike(title))
//            .and(BookSpecs.genreEqual(genre));

        Specification<Book> specs = Specification.where((root, query, cb) -> cb.conjunction());

        if (isbn != null) {
            specs = specs.and(isbnEqual(isbn));
        }

        if (title != null) {
            specs = specs.and(titleLike(title));
        }

        if (genre != null) {
            specs = specs.and(genreEqual(genre));
        }

        if (pubYear != null) {
            specs = specs.and(pubYearEqual(pubYear));
        }

        if (authorName != null) {
            specs = specs.and(authorNameLike(authorName));
        }

        return repository.findAll(specs);
    }

    public void update(Book book) {
        if (book.getId() == null)
            throw new IllegalArgumentException("Book not found in the DB");

        validator.validate(book);
        repository.save(book);
    }
}
