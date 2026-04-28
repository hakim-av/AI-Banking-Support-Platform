package com.appineco.aibankingsupportplatform.audit;

import org.springframework.stereotype.Service;

@Service
public class AiAuditService {

    private final AiAuditRepository aiAuditRepository;

    public AiAuditService(AiAuditRepository aiAuditRepository) {
        this.aiAuditRepository = aiAuditRepository;
    }

    public void save(String customerId, String userMessage, String aiAnswer) {
        aiAuditRepository.save(new AiAuditLog(customerId, userMessage, aiAnswer));
    }
}
