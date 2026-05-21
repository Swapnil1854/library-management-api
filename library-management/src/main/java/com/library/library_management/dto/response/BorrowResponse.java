package com.library.library_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowResponse {

    private Long id;
    private String bookTitle;    // just the title, not the whole Book object
    private String bookAuthor;
    private LocalDateTime borrowDate;
    private LocalDateTime returnDate;
    private String status;       // BORROWED or RETURNED
}