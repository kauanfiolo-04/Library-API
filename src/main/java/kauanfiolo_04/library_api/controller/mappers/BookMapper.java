package kauanfiolo_04.library_api.controller.mappers;

import kauanfiolo_04.library_api.controller.dto.RegisterBookDTO;
import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.repository.AuthorRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class BookMapper {

    @Autowired
    AuthorRepository authorRepository;

    @Mapping(
        target = "author",
        expression = "java( authorRepository.findById(dto.authorId()).orElse(null) )"
    )
    public abstract Book toEntity(RegisterBookDTO dto);
}
