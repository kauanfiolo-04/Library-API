package kauanfiolo_04.library_api.repository.specs;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import kauanfiolo_04.library_api.model.Book;
import kauanfiolo_04.library_api.model.BookGenre;
import org.springframework.data.jpa.domain.Specification;

public class BookSpecs {

    public static Specification<Book> isbnEqual(String isbn) {
        // where isbn = :isbn
        return (root, query, cb) ->
            cb.equal(root.get("isbn"), isbn);
    }

    public static Specification<Book> titleLike(String title) {
        // upper(livro.title) like (%:param%)
        return (root, query, cb) ->
            cb.like(cb.upper(root.get("title")), "%" + title.toUpperCase() + "%");
    }

    public static Specification<Book> genreEqual(BookGenre genre) {
        return (root, query, cb) ->
            cb.equal(root.get("genre"), genre);
    }

    public static Specification<Book> pubYearEqual(Integer pubYear) {
        // and to_char(publish_date, 'YYYY') = :pubYear
        return (root, query, cb) ->
            cb.equal(
                cb.function("to_char", String.class, root.get("publishDate"), cb.literal("YYYY")),
                pubYear.toString()
            );
    }

    public static Specification<Book> authorNameLike(String authorName) {
        return (root, query, cb) -> {
            Join<Object, Object> joinAuthor = root.join("author", JoinType.LEFT);

            return cb.like(cb.upper(joinAuthor.get("name")), "%" + authorName.toUpperCase() + "%");

            // return cb.like(cb.upper(root.get("author").get("name")), "%" + authorName.toUpperCase() + "%");
        };
    }
}
