package com.appineco.aibankingsupportplatform.chat;

import com.appineco.aibankingsupportplatform.audit.AiAuditService;
import com.appineco.aibankingsupportplatform.transaction.TransactionTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankingChatService {

    private final ChatClient chatClient;
    private final TransactionTools transactionTools;
    private final AiAuditService aiAuditService;

    public BankingChatService(
            ChatClient.Builder chatClientBuilder,
            TransactionTools transactionTools,
            AiAuditService aiAuditService
    ) {
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        You are an AI assistant for a banking support team.

                        Rules:
                        - Help support agents understand banking transactions.
                        - Never invent transaction data.
                        - If transaction data is required, use available tools.
                        - Explain decline reasons clearly.
                        - Do not expose sensitive personal data.
                        - Give practical next steps for the support agent.
                        - Keep answers concise and professional.
                        """)
                .build();

        this.transactionTools = transactionTools;
        this.aiAuditService = aiAuditService;
    }

    public BankingChatResponse chat(BankingChatRequest request) {
        String answer = chatClient
                .prompt()
                .user("""
                        Customer id: %s

                        Support agent question:
                        %s
                        """.formatted(request.customerId(), request.message()))
                .tools(transactionTools)
                .call()
                .content();

        aiAuditService.save(
                request.customerId(),
                request.message(),
                answer
        );

        return new BankingChatResponse(
                answer,
                detectIntent(request.message()),
                buildNextSteps(answer)
        );
    }

    private String detectIntent(String message) {
        String normalized = message.toLowerCase();

        if (normalized.contains("declined") || normalized.contains("failed")) {
            return "EXPLAIN_DECLINED_TRANSACTION";
        }

        if (normalized.contains("last") && normalized.contains("transaction")) {
            return "LIST_RECENT_TRANSACTIONS";
        }

        return "GENERAL_SUPPORT_QUESTION";
    }

    private List<String> buildNextSteps(String answer) {
        return List.of(
                "Verify customer identity before sharing transaction details.",
                "Check whether the customer recognizes the transaction.",
                "Escalate to fraud review if the customer reports suspicious activity."
        );
    }
}
