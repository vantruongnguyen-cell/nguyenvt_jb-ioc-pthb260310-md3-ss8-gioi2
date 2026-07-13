package org.example.session8.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.example.session8.annotation.ExistingBookId;

@Data
public class BorrowCreateDTO {

    @NotBlank(message = "Username không được để trống")
    private String username;

    @ExistingBookId
    private Long bookId;
}