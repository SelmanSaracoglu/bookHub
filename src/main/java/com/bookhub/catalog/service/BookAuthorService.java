package com.bookhub.catalog.service;


import com.bookhub.catalog.repo.AuthorRepository;
import com.bookhub.catalog.repo.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookAuthorService {

    private final BookRepository books;
    private final AuthorRepository authors;

    public BookAuthorService(BookRepository books, AuthorRepository authors) {
        this.books = books;
        this.authors = authors;
    }

    @Transactional
    public void assign(Long bookId, Long authorId) {
        if (!books.existsById(bookId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        if (!authors.existsById(authorId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found");
        books.assignAuthor(bookId, authorId); // 0 = zaten vardı, 1 = eklendi
    }

    @Transactional
    public void unassign(Long bookId, Long authorId) {
        if (!books.existsById(bookId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        if (!authors.existsById(authorId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found");
        books.unassignAuthor(bookId, authorId); // 0 = zaten yoktu, 1 = silindi
    }
}
