package org.example.session8.repository;

import org.example.session8.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository
        extends JpaRepository<Borrow, Long> {
}