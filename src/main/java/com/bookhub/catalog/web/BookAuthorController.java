package com.bookhub.catalog.web;


import com.bookhub.catalog.service.BookAuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books/{bookId}/authors/{authorId}")
public class BookAuthorController {

    private final BookAuthorService service;
    public BookAuthorController(BookAuthorService service) { this.service = service; }

    // Assign (idempotent) → 204
    @PutMapping
    public ResponseEntity<Void> assign(@PathVariable Long bookId, @PathVariable Long authorId) {
        service.assign(bookId, authorId);
        return ResponseEntity.noContent().build();
    }

    // Unassign (idempotent) → 204
    @DeleteMapping
    public ResponseEntity<Void> unassign(@PathVariable Long bookId, @PathVariable Long authorId) {
        service.unassign(bookId, authorId);
        return ResponseEntity.noContent().build();
    }
}
