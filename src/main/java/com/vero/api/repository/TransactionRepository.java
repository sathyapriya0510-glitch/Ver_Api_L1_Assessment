package com.vero.api.repository;

import com.vero.api.model.Category;
import com.vero.api.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
<<<<<<< HEAD
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByAccountId(Long accountId);

    List<Transaction> findByCategory(Category category);

    List<Transaction> findByTransactionDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    @Query("""
            SELECT t
            FROM Transaction t
            WHERE t.category = :category
            AND YEAR(t.transactionDate) = :year
            AND MONTH(t.transactionDate) = :month
            """)
    List<Transaction> findByCategoryAndMonth(
            Category category,
            int year,
            int month
    );
}
=======

import java.util.List;

/**
 * Data access layer for Transaction entities. Extends Spring Data JPA to provide
 * standard CRUD operations and custom query methods.
 */
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountId(Long accountId);

    List<Transaction> findByCategory(Category category);
}
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
