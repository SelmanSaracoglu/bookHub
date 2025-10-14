package com.bookhub.catalog.web.mapper;

import com.bookhub.catalog.domain.Book;
import com.bookhub.catalog.web.dto.BookCreateRequest;
import com.bookhub.catalog.web.dto.BookResponse;

public class BookMapper {

    public static Book toEntity(BookCreateRequest req){
        Book b = new Book();
        b.setTitle(req.getTitle());
        b.setIsbn(req.getIsbn());
        b.setDescription(req.getDescription());
        b.setPublicationDate(req.getPublicationDate());
        b.setPrice(req.getPrice());
        b.setPages(req.getPages());
        // status, createdAt/updatedAt entity içinde yönetilecek
        return b;
    }

    public  static BookResponse toResponse(Book b) {
        BookResponse res = new BookResponse();
        res.setId(b.getId());
        res.setTitle(b.getTitle());
        res.setIsbn(b.getIsbn());
        res.setDescription(b.getDescription());
        res.setPublicationDate(b.getPublicationDate());
        res.setPrice(b.getPrice());
        res.setPages(b.getPages());
        res.setStatus(b.getStatus());
        res.setCreatedAt(b.getCreatedAt());
        res.setUpdatedAt(b.getUpdatedAt());
        return res;
    }
}
