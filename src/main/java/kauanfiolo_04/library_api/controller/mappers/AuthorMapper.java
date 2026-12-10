package kauanfiolo_04.library_api.controller.mappers;

import kauanfiolo_04.library_api.controller.dto.AuthorDTO;
import kauanfiolo_04.library_api.model.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    Author toEntity(AuthorDTO dto);

    AuthorDTO toDTO(Author author);
}
