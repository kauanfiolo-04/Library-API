package kauanfiolo_04.library_api.controller;

import jakarta.validation.Valid;
import kauanfiolo_04.library_api.controller.dto.RegisterBookDTO;
import kauanfiolo_04.library_api.controller.dto.ResponseError;
import kauanfiolo_04.library_api.controller.mappers.BookMapper;
import kauanfiolo_04.library_api.exception.DuplicatedRegisterException;
import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController implements GenericController {

    private final BookService service;
    private final BookMapper mapper;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody @Valid RegisterBookDTO dto) {
        try {
            Book book = mapper.toEntity(dto);
            service.save(book);

            URI location = generateHeaderLocation(book.getId());

            return ResponseEntity.created(location).build();
        } catch (DuplicatedRegisterException e) {
            ResponseError errorDTO = ResponseError.conflict(e.getMessage());

            return ResponseEntity.status(errorDTO.status()).body(errorDTO);
        }
    }
}
