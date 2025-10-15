package com.bookhub.catalog.web;


import com.bookhub.catalog.domain.Book;
import com.bookhub.catalog.service.BookService;
import com.bookhub.catalog.web.dto.BookCreateRequest;
import com.bookhub.catalog.web.dto.BookResponse;
import com.bookhub.catalog.web.dto.BookUpdateRequest;
import com.bookhub.catalog.web.mapper.BookMapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService service;
    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Book> list(Pageable pageable) {
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public Book get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookCreateRequest req) {
        Book saved = service.create(req);
        return ResponseEntity
                .created(URI.create("/api/v1/books/" + saved.getId()))
                .body(BookMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookUpdateRequest req) {
        Book saved = service.update(id, req);
        return BookMapper.toResponse(saved);
    }

    @DeleteMapping("/{id}")
    public org.springframework.http.ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build(); // 204
    }


}
