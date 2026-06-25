package com.vero.api.dto;

import com.vero.api.model.Transaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
<<<<<<< HEAD
import lombok.Getter;
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Outbound response payload representing a transaction.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
<<<<<<< HEAD
@Getter
public class TransactionResponse {

    private Long id;
    private Long accountId;
    private BigDecimal amount;
    private String description;
    private String category;
=======
public class TransactionResponse {

    private Long id;
    private BigDecimal amount;
    private String description;
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
    private LocalDate transactionDate;

    public static TransactionResponse fromTransaction(Transaction t) {
        return TransactionResponse.builder()
                .id(t.getId())
<<<<<<< HEAD
                .accountId(t.getAccountId())
                .amount(t.getAmount())
                .description(t.getDescription())
                .category(t.getCategory().name())
=======
                .amount(t.getAmount())
                .description(t.getDescription())
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
                .transactionDate(t.getTransactionDate())
                .build();
    }
}
