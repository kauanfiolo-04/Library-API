package kauanfiolo_04.library_api.controller;

import jakarta.validation.Valid;
import kauanfiolo_04.library_api.controller.dto.RegisterBookDTO;
import kauanfiolo_04.library_api.controller.dto.ResponseError;
import kauanfiolo_04.library_api.controller.dto.SearchBookResponseDTO;
import kauanfiolo_04.library_api.controller.mappers.BookMapper;
import kauanfiolo_04.library_api.exception.DuplicatedRegisterException;
import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.model.BookGenre;
import kauanfiolo_04.library_api.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController implements GenericController {

    private final BookService service;
    private final BookMapper mapper;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody @Valid RegisterBookDTO dto) {
        Book book = mapper.toEntity(dto);
        service.save(book);

        URI location = generateHeaderLocation(book.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SearchBookResponseDTO> getDetails(@PathVariable("id") String id) {
        return service.getById(UUID.fromString(id))
            .map(book -> {
                var dto = mapper.toDTO(book);

                return ResponseEntity.ok(dto);
            }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        return service.getById(UUID.fromString(id))
            .map(book -> {
                service.delete(book);
                return ResponseEntity.noContent().build();
            }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<SearchBookResponseDTO>> search(
        @RequestParam(value = "isbn", required = false)
        String isbn,
        @RequestParam(value = "title", required = false)
        String title,
        @RequestParam(value = "author-name", required = false)
        String authorName,
        @RequestParam(value = "genre", required = false)
        BookGenre genre,
        @RequestParam(value = "pub-year", required = false)
        Integer pubYear
    ) {
        var result = service.search(isbn, title, authorName, genre, pubYear);

        var response = result.stream().map(mapper::toDTO).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable("id") String id, @RequestBody @Valid RegisterBookDTO dto) {
        return service.getById(UUID.fromString(id))
            .map(book -> {
                Book aux = mapper.toEntity(dto);

                book.setPublishDate(aux.getPublishDate());
                book.setIsbn(aux.getIsbn());
                book.setPrice(aux.getPrice());
                book.setGenre(aux.getGenre());
                book.setTitle(aux.getTitle());
                book.setAuthor(aux.getAuthor());

                service.update(book);

                return ResponseEntity.noContent().build();
            }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
