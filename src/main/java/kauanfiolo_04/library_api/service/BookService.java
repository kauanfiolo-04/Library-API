package kauanfiolo_04.library_api.service;

import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public Book save(Book book) {
        return repository.save(book);
    }
}
