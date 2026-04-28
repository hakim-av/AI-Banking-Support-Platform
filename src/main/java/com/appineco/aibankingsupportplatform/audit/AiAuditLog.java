package com.appineco.aibankingsupportplatform.audit;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "ai_audit_logs")
public class AiAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;

    @Column(nullable = false, length = 4000)
    private String userMessage;

    @Column(nullable = false, length = 8000)
    private String aiAnswer;

    @Column(nullable = false)
    private Instant createdAt;

    protected AiAuditLog() {
    }

    public AiAuditLog(String customerId, String userMessage, String aiAnswer) {
        this.customerId = customerId;
        this.userMessage = userMessage;
        this.aiAnswer = aiAnswer;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public String getAiAnswer() {
        return aiAnswer;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
