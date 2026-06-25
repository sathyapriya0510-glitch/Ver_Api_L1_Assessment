package com.vero.api.service;

import com.vero.api.dto.TransactionRequest;
import com.vero.api.model.Category;
import com.vero.api.model.Transaction;
import com.vero.api.repository.TransactionRepository;
import com.vero.api.util.BudgetCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
<<<<<<< HEAD
// import java.util.Collections;
=======
import java.util.Collections;
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;

    @Override
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    @Override
    public Optional<Transaction> getTransactionById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Transaction> getTransactionsByAccount(Long accountId) {
        return repository.findByAccountId(accountId);
    }

    @Override
<<<<<<< HEAD
    public List<Transaction> getTransactionsByDateRange(
            LocalDate startDate,
            LocalDate endDate) {

    if (startDate == null || endDate == null) {
        throw new IllegalArgumentException(
                "Start date and end date must not be null");
    }

    if (startDate.isAfter(endDate)) {
        throw new IllegalArgumentException(
                "Start date cannot be after end date");
    }

    return repository.findByTransactionDateBetween(
            startDate,
            endDate);
}

=======
    public List<Transaction> getTransactionsByDateRange(LocalDate startDate, LocalDate endDate) {
        // TODO: implement date range filtering
        return Collections.emptyList();
    }

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
    @Override
    public Transaction createTransaction(TransactionRequest request) {
        Transaction transaction = Transaction.builder()
                .accountId(request.getAccountId())
                .amount(request.getAmount())
                .description(request.getDescription())
                .category(request.getCategory())
                .transactionDate(request.getTransactionDate())
                .build();
        return repository.save(transaction);
    }

    @Override
    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Map<Category, BigDecimal> calculateMonthlySpend(int year, int month) {
        LocalDate startOfMonth = LocalDate.of(year, month, 1);
        LocalDate endOfMonth = startOfMonth.withDayOfMonth(startOfMonth.lengthOfMonth());

        return repository.findAll().stream()
<<<<<<< HEAD
                .filter(t ->
                   !t.getTransactionDate().isBefore(startOfMonth)
                && !t.getTransactionDate().isAfter(endOfMonth))
=======
                .filter(t -> t.getTransactionDate().isAfter(startOfMonth)
                        && !t.getTransactionDate().isAfter(endOfMonth))
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        Collectors.reducing(BigDecimal.ZERO, Transaction::getAmount, BigDecimal::add)
                ));
    }

    @Override
    public Map<Category, BigDecimal> getTopSpendingCategories(List<Transaction> transactions, int topN) {
        return BudgetCalculator.getTopSpendingCategories(transactions, topN);
    }

    public List<Transaction> getCategoryTransactionsForMonth(Category category, int year, int month) {
        return repository.findByCategoryAndMonth(category, year, month);
    }
}
