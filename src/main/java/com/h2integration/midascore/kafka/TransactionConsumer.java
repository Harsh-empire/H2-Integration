package com.h2integration.midascore.kafka;

import com.h2integration.midascore.messaging.TransactionMessage;
import com.h2integration.midascore.service.TransactionResult;
import com.h2integration.midascore.service.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionConsumer {

    private static final Logger log = LoggerFactory.getLogger(TransactionConsumer.class);

    private final TransactionService transactionService;

    public TransactionConsumer(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @KafkaListener(
            topics = "${midas.kafka.topic:transactions}",
            groupId = "${spring.kafka.consumer.group-id:midas-core}",
            autoStartup = "${midas.kafka.listener.auto-start:false}"
    )
    public void consume(TransactionMessage message) {
        TransactionResult result = transactionService.process(message);
        log.info("Transaction {} processed with status {}", message.transactionId(), result.status());
    }
}
