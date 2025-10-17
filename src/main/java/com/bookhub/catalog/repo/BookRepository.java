package com.bookhub.catalog.repo;

import com.bookhub.catalog.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Modifying
    @Query(value = "INSERT IGNORE INTO book_authors (book_id, author_id) VALUES (:bookId, :authorId)", nativeQuery = true)
    int assignAuthor(@Param("bookId") Long bookId, @Param("authorId") Long authorId);

    @Modifying
    @Query(value = "DELETE FROM book_authors WHERE book_id = :bookId AND author_id = :authorId", nativeQuery = true)
    int unassignAuthor(@Param("bookId") Long bookId, @Param("authorId") Long authorId);

}
