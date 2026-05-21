package com.library.library_management.repository;

import com.library.library_management.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Search books by title (case insensitive)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search books by author
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Find by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Find all books that have at least 1 available copy
    List<Book> findByAvailableCopiesGreaterThan(int copies);
}