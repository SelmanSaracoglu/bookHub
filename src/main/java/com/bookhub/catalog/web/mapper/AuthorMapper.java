package com.bookhub.catalog.web.mapper;

import com.bookhub.catalog.domain.Author;
import com.bookhub.catalog.web.dto.AuthorCreateRequest;
import com.bookhub.catalog.web.dto.AuthorResponse;

public class AuthorMapper {

    public static Author toEntity(AuthorCreateRequest req){
        Author a = new Author();
        a.setName(req.getName());
        a.setBio(req.getBio());
        a.setBirthDate(req.getBirthDate());
        return a;
    }

    public static AuthorResponse toResponse(Author a) {
        AuthorResponse res = new AuthorResponse();
        res.setId(a.getId());
        res.setName(a.getName());
        res.setBio(a.getBio());
        res.setBirthDate(a.getBirthDate());
        res.setCreatedAt(a.getCreatedAt());
        res.setUpdatedAt(a.getUpdatedAt());
        return res;
    }


}
