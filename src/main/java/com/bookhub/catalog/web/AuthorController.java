package com.bookhub.catalog.web;

import com.bookhub.catalog.domain.Author;
import com.bookhub.catalog.service.AuthorService;
import com.bookhub.catalog.web.dto.AuthorCreateRequest;
import com.bookhub.catalog.web.dto.AuthorResponse;
import com.bookhub.catalog.web.dto.AuthorUpdateRequest;
import com.bookhub.catalog.web.mapper.AuthorMapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/authors")
public class AuthorController {

    private final AuthorService service;
    public AuthorController(AuthorService service) {this.service = service; }

    @GetMapping
    public Page<Author> list (Pageable pageable) {
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public Author get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@Valid @RequestBody AuthorCreateRequest req) {
        Author saved = service.create(req);
        AuthorResponse body = AuthorMapper.toResponse(saved);
        return ResponseEntity
                .created(URI.create("/api/v1/authors/" + saved.getId()))
                .body(body);
    }

    @PutMapping("/{id}")
    public AuthorResponse update(@PathVariable Long id, @Valid @RequestBody AuthorUpdateRequest req){
        var saved = service.update(id, req);
        return AuthorMapper.toResponse(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }



    


}
