package com.demo;



import java.util.List;

import org.springframework.stereotype.Repository;
@Repository
public interface TransactionRepository  {
    List<Transaction> findByAccountId(String accountId);
}
