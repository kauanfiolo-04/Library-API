package kauanfiolo_04.library_api.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.hibernate.validator.constraints.ISBN;

import kauanfiolo_04.library_api.model.BookGenre;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record RegisterBookDTO(
    @ISBN(message = "invalid ISBN")
    @NotBlank(message = "required field")
    String isbn,
    @NotBlank(message = "required field")
    String title,
    @NotNull(message = "required field")
    @Past(message = "Can't be a future date")
    LocalDate publishDate,
    BookGenre genre,
    BigDecimal price,
    @NotNull(message = "required field")
    UUID authorId
) {
}
