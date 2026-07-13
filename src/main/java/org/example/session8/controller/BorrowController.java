package org.example.session8.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session8.dto.BorrowCreateDTO;
import org.example.session8.entity.Borrow;
import org.example.session8.repository.BorrowRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowRepository borrowRepository;

    @PostMapping
    public ResponseEntity<Borrow> createBorrow(
            @Valid @RequestBody BorrowCreateDTO dto
    ) {

        Borrow borrow = Borrow.builder()
                .username(dto.getUsername())
                .bookId(dto.getBookId())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(borrowRepository.save(borrow));
    }
}