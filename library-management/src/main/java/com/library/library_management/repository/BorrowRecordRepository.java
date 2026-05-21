package com.library.library_management.repository;

import com.library.library_management.model.BorrowRecord;
import com.library.library_management.model.BorrowStatus;
import com.library.library_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    // Get all borrow records for a specific user
    List<BorrowRecord> findByUser(User user);

    // Get all active borrows for a user (books not returned yet)
    List<BorrowRecord> findByUserAndStatus(User user, BorrowStatus status);

    // Check if a user already has this book borrowed
    Optional<BorrowRecord> findByUserAndBookIdAndStatus(
            User user, Long bookId, BorrowStatus status);
}