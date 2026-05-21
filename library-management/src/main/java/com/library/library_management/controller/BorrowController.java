package com.library.library_management.controller;

import com.library.library_management.dto.response.BorrowResponse;
import com.library.library_management.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/borrow")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    // POST /api/borrow/1
    @PostMapping("/{bookId}")
    public ResponseEntity<BorrowResponse> borrowBook(
            @PathVariable Long bookId,
            Principal principal) {
        return ResponseEntity.ok(
                borrowService.borrowBook(bookId, principal.getName()));
    }

    // PUT /api/borrow/return/1
    @PutMapping("/return/{bookId}")
    public ResponseEntity<BorrowResponse> returnBook(
            @PathVariable Long bookId,
            Principal principal) {
        return ResponseEntity.ok(
                borrowService.returnBook(bookId, principal.getName()));
    }

    // GET /api/borrow/my-books
    @GetMapping("/my-books")
    public ResponseEntity<List<BorrowResponse>> getMyBooks(Principal principal) {
        return ResponseEntity.ok(
                borrowService.getMyBooks(principal.getName()));
    }
}