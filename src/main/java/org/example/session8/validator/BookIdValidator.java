package org.example.session8.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.example.session8.annotation.ExistingBookId;
import org.example.session8.repository.BookRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookIdValidator
        implements ConstraintValidator<ExistingBookId, Long> {

    private final BookRepository bookRepository;

    @Override
    public boolean isValid(
            Long value,
            ConstraintValidatorContext context
    ) {

        if (value == null) {
            return false;
        }

        return bookRepository.existsById(value);
    }
}