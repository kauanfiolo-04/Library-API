package kauanfiolo_04.library_api.validator;

import kauanfiolo_04.library_api.exception.DuplicatedRegisterException;
import kauanfiolo_04.library_api.exception.InvalidFieldException;
import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BookValidator {

    private static final int YEAR_REQUIRED_PRICE = 2020;

    private final BookRepository repository;

    public void validate(Book book) {
        if (existsRegisteredBook(book)) throw new DuplicatedRegisterException("ISBN already registered.");

        if (isRequiredPriceNull(book))
            throw new InvalidFieldException("price",
                "Books with publish year since " + YEAR_REQUIRED_PRICE + ", price is required."
            );
    }

    private boolean isRequiredPriceNull(Book book) {
        return book.getPrice() == null
            && book.getPublishDate().getYear() >= YEAR_REQUIRED_PRICE;
    }

    private boolean existsRegisteredBook(Book book) {
        Optional<Book> foundedBook = repository.findByIsbn(book.getIsbn());

        if (book.getId() == null) return foundedBook.isPresent();

        return foundedBook
            .map(Book::getId)
            .stream()
            .anyMatch(id -> !id.equals(book.getId()));
    }
}
