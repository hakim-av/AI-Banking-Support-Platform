package com.appineco.aibankingsupportplatform.transaction;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransactionTools {

    private final TransactionService transactionService;

    public TransactionTools(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @Tool(description = "Find banking transaction details by transaction id")
    public Transaction findTransactionById(
            @ToolParam(description = "Bank transaction id, for example TX-1001")
            String transactionId
    ) {
        return transactionService.findTransactionById(transactionId);
    }

    @Tool(description = "Find last 5 transactions for a customer")
    public List<Transaction> findLastTransactions(
            @ToolParam(description = "Customer id, for example CUST-1001")
            String customerId
    ) {
        return transactionService.findLastTransactions(customerId);
    }
}
