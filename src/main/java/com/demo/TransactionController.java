package com.demo;



import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// BUG 1: No @RequestMapping versioning - should be /api/v1/transactions
@RestController
@RequestMapping("/transactions")
public class TransactionController {

    // BUG 2: Field injection again
    @Autowired
    private TransactionService transactionService;

    // BUG 3: Using @RequestParam instead of a proper request DTO
    // BUG 4: No @Valid or input validation annotations
    // BUG 5: Returns raw Transaction entity - should use DTO/response wrapper
    @PostMapping
    public Transaction createTransaction(
            @RequestParam String accountId,
            @RequestParam BigDecimal amount,
            @RequestParam String type,
            @RequestParam String description) {
        return transactionService.createTransaction(accountId, amount, type, description);
    }

    // BUG 6: Returns null to client when not found - should return 404
    @GetMapping("/{id}")
    public Transaction getTransaction(@PathVariable Long id) {
        return transactionService.getTransaction(id);
    }

    // BUG 7: No pagination support
    @GetMapping("/account/{accountId}")
    public List<Transaction> getByAccount(@PathVariable String accountId) {
        return transactionService.getTransactionsByAccount(accountId);
    }

    // BUG 8: DELETE is destructive with no confirmation, no auth check
    // BUG 9: Returns void - should return 204 No Content or confirmation
    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
    }
}