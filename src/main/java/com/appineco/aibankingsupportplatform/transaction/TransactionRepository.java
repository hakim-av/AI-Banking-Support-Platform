package com.appineco.aibankingsupportplatform.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findTop5ByCustomerIdOrderByCreatedAtDesc(String customerId);
}
