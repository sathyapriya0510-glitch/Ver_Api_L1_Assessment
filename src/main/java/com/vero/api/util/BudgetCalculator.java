package com.vero.api.util;

import com.vero.api.model.Category;
import com.vero.api.model.Transaction;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
<<<<<<< HEAD
import java.util.stream.Collectors;
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

public final class BudgetCalculator {

    private BudgetCalculator() {
    }

    /**
     * Groups the provided transactions by category, sums the total amount spent
     * per category, and returns the top N categories by total spend in descending order.
     *
     * The returned map preserves insertion order and contains at most {@code topN} entries.
     * If there are fewer distinct categories than {@code topN}, all categories are returned.
     *
     * @param transactions the list of transactions to analyse; must not be null
     * @param topN         the maximum number of categories to return; must be greater than zero
     * @return a map of Category to total spend, sorted descending by spend, limited to topN entries
     */
<<<<<<< HEAD
public static Map<Category, BigDecimal> getTopSpendingCategories(
        List<Transaction> transactions,
        int limit) {

    return transactions.stream()
            .collect(Collectors.groupingBy(
                    Transaction::getCategory,
                    Collectors.reducing(
                            BigDecimal.ZERO,
                            Transaction::getAmount,
                            BigDecimal::add)))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<Category, BigDecimal>comparingByValue().reversed())
            .limit(limit)
            .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    Map.Entry::getValue,
                    (a, b) -> a,
                    LinkedHashMap::new));
}
=======
    public static Map<Category, BigDecimal> getTopSpendingCategories(List<Transaction> transactions, int topN) {
        // TODO: implement
        return new LinkedHashMap<>();
    }
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
}
