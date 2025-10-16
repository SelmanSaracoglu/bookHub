package com.bookhub.catalog.service;

import com.bookhub.catalog.domain.Author;
import com.bookhub.catalog.repo.AuthorRepository;
import com.bookhub.catalog.web.dto.AuthorCreateRequest;
import com.bookhub.catalog.web.dto.AuthorUpdateRequest;
import com.bookhub.catalog.web.mapper.AuthorMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    private final AuthorRepository repo;
    public AuthorService(AuthorRepository repo) { this.repo = repo; }

    public Page<Author> list(Pageable pageable) { return repo.findAll(pageable); }

    public Author get(Long id) {
        return repo.findById(id).orElseThrow(() ->
            new  org.springframework.web.server.ResponseStatusException(
                 org.springframework.http.HttpStatus.NOT_FOUND, "Author not found"));
    }

    public Author create(AuthorCreateRequest req) {
        Author entity = AuthorMapper.toEntity(req);
        return repo.save(entity);
    }

    public Author update(Long id, AuthorUpdateRequest req){
        Author a = get(id);
        a.setName(req.getName());
        a.setBio(req.getBio());
        a.setBirthDate(req.getBirthDate());
        return repo.save(a);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND, "Author not found");
        }
        repo.deleteById(id);
    }


}
