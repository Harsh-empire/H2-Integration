package com.h2integration.midascore.repository;

import com.h2integration.midascore.domain.TransactionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRecordRepository extends JpaRepository<TransactionRecord, Long> {
}
