package com.h2integration.midascore.service;

import com.h2integration.midascore.domain.TransactionRecord;
import com.h2integration.midascore.domain.User;
import com.h2integration.midascore.messaging.TransactionMessage;
import com.h2integration.midascore.repository.TransactionRecordRepository;
import com.h2integration.midascore.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.Optional;

@Service
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    private final UserRepository userRepository;
    private final TransactionRecordRepository transactionRecordRepository;

    public TransactionService(UserRepository userRepository, TransactionRecordRepository transactionRecordRepository) {
        this.userRepository = userRepository;
        this.transactionRecordRepository = transactionRecordRepository;
    }

    @Transactional
    public TransactionResult process(TransactionMessage message) {
        Optional<User> senderOpt = userRepository.findById(message.senderId());
        Optional<User> recipientOpt = userRepository.findById(message.recipientId());

        if (senderOpt.isEmpty() || recipientOpt.isEmpty()) {
            log.debug("Discarded transaction {} due to invalid participants", message.transactionId());
            return TransactionResult.invalidUser();
        }

        BigDecimal normalizedAmount = message.amount().setScale(2, RoundingMode.HALF_UP);
        if (normalizedAmount.signum() <= 0) {
            log.debug("Discarded transaction {} due to non-positive amount", message.transactionId());
            return TransactionResult.insufficientFunds();
        }

        User sender = senderOpt.get();
        User recipient = recipientOpt.get();

        if (sender.getBalance().compareTo(normalizedAmount) < 0) {
            log.debug("Discarded transaction {} due to insufficient funds", message.transactionId());
            return TransactionResult.insufficientFunds();
        }

        sender.debit(normalizedAmount);
        recipient.credit(normalizedAmount);

        TransactionRecord record = new TransactionRecord(
                message.transactionId(),
                normalizedAmount,
                Instant.now(),
                sender,
                recipient
        );
        transactionRecordRepository.save(record);

        log.debug("Recorded transaction {}", message.transactionId());
        return TransactionResult.accepted();
    }
}
