package com.bookhub.catalog.service;

import com.bookhub.catalog.domain.Book;
import com.bookhub.catalog.repo.BookRepository;
import com.bookhub.catalog.web.dto.BookUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository repo;
    public BookService(BookRepository repo) { this.repo = repo; }

    public Page<Book> list(Pageable pageable) { return repo.findAll(pageable); }

    public Book get(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND, "Book not found"));
    }

    public Book create(com.bookhub.catalog.web.dto.BookCreateRequest req) {
        var entity = com.bookhub.catalog.web.mapper.BookMapper.toEntity(req);
        return repo.save(entity);
    }

    public Book update(Long id, BookUpdateRequest req){
        Book b = get(id); // mevcut metot 404 atıyor
        b.setTitle(req.getTitle());
        if (req.getIsbn() != null) b.setIsbn(req.getIsbn());
        b.setDescription(req.getDescription());
        b.setPublicationDate(req.getPublicationDate());
        b.setPrice(req.getPrice());
        b.setPages(req.getPages());
        return repo.save(b);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND, "Book not found");
        }
        repo.deleteById(id); // FK varsa GlobalExceptionHandler 409 döndürecek
    }
}
