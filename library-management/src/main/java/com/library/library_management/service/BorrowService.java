package com.library.library_management.service;

import com.library.library_management.dto.response.BorrowResponse;
import com.library.library_management.model.*;
import com.library.library_management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    // ── BORROW A BOOK ─────────────────────────────────
    public BorrowResponse borrowBook(Long bookId, String userEmail) {

        // Find user
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Find book
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Check if book is available
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available for: " + book.getTitle());
        }

        // Check if user already borrowed this book
        borrowRecordRepository.findByUserAndBookIdAndStatus(
                        user, bookId, BorrowStatus.BORROWED)
                .ifPresent(b -> { throw new RuntimeException(
                        "You already borrowed this book"); });

        // Decrease available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        // Create borrow record
        BorrowRecord record = BorrowRecord.builder()
                .user(user)
                .book(book)
                .build();

        return toResponse(borrowRecordRepository.save(record));
    }

    // ── RETURN A BOOK ─────────────────────────────────
    public BorrowResponse returnBook(Long bookId, String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Find active borrow record
        BorrowRecord record = borrowRecordRepository
                .findByUserAndBookIdAndStatus(user, bookId, BorrowStatus.BORROWED)
                .orElseThrow(() -> new RuntimeException(
                        "No active borrow found for this book"));

        // Update record
        record.setStatus(BorrowStatus.RETURNED);
        record.setReturnDate(LocalDateTime.now());
        borrowRecordRepository.save(record);

        // Increase available copies
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return toResponse(record);
    }

    // ── GET MY BORROWED BOOKS ─────────────────────────
    public List<BorrowResponse> getMyBooks(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return borrowRecordRepository.findByUser(user)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ── MAPPER ────────────────────────────────────────
    private BorrowResponse toResponse(BorrowRecord record) {
        return new BorrowResponse(
                record.getId(),
                record.getBook().getTitle(),
                record.getBook().getAuthor(),
                record.getBorrowDate(),
                record.getReturnDate(),
                record.getStatus().name()
        );
    }
}