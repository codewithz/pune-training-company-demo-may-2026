package com.demo;



import com.demo.Transaction;
import com.demo.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

// TODO: Add proper logging
@Service
public class TransactionService {

    // BUG 1: Field injection instead of constructor injection
    @Autowired
    private TransactionRepository transactionRepository;

    // BUG 2: No input validation at all
    public Transaction createTransaction(String accountId, BigDecimal amount, String type, String description) {
        Transaction t = new Transaction();
        t.setAccountId(accountId);
        t.setAmount(amount);
        t.setType(type);
        t.setTimestamp(LocalDateTime.now());
        t.setDescription(description);

        // BUG 3: No check for negative amounts
        // BUG 4: No validation that 'type' is CREDIT or DEBIT
      //  return transactionRepository.save(t);
      return null;
    }

    // BUG 5: Returns null instead of throwing proper exception
    public Transaction getTransaction(Long id) {
       // return transactionRepository.findById(id).orElse(null);
    }

    // BUG 6: No pagination - could return millions of records
    public List<Transaction> getTransactionsByAccount(String accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    // BUG 7: Deletes without any audit trail or soft delete
    public void deleteTransaction(Long id) {
      //  transactionRepository.deleteById(id);
    }

    // BUG 8: Business logic belongs in domain model, not service
    public boolean isHighValue(Transaction t) {
        return t.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
