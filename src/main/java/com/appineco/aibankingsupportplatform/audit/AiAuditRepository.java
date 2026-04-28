package com.appineco.aibankingsupportplatform.audit;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AiAuditRepository extends JpaRepository<AiAuditLog, Long> {
}
