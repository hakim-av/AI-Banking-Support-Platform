package com.appineco.aibankingsupportplatform.transaction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    private String id;

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private String merchantName;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String declineReasonCode;

    @Column(nullable = false)
    private Integer fraudScore;

    @Column(nullable = false)
    private Instant createdAt;

    protected Transaction() {
    }

    public Transaction(
            String id,
            String customerId,
            BigDecimal amount,
            String currency,
            String merchantName,
            String status,
            String declineReasonCode,
            Integer fraudScore,
            Instant createdAt
    ) {
        this.id = id;
        this.customerId = customerId;
        this.amount = amount;
        this.currency = currency;
        this.merchantName = merchantName;
        this.status = status;
        this.declineReasonCode = declineReasonCode;
        this.fraudScore = fraudScore;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public String getStatus() {
        return status;
    }

    public String getDeclineReasonCode() {
        return declineReasonCode;
    }

    public Integer getFraudScore() {
        return fraudScore;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
