package com.h2integration.midascore;

import com.h2integration.midascore.kafka.TransactionConsumer;
import com.h2integration.midascore.messaging.TransactionMessage;
import com.h2integration.midascore.repository.TransactionRecordRepository;
import com.h2integration.midascore.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.math.BigDecimal;
import java.util.List;
import java.math.RoundingMode;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class TaskThreeTests {

    @Autowired
    private TransactionConsumer consumer;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRecordRepository transactionRecordRepository;

    @Test
    void recordsOnlyValidTransactionsAndUpdatesBalances() {
        List<TransactionMessage> messages = List.of(
                new TransactionMessage("tx-1", 2L, 1L, new BigDecimal("150.00")),
                new TransactionMessage("tx-2", 1L, 2L, new BigDecimal("50.00")),
                new TransactionMessage("tx-3", 1L, 4L, new BigDecimal("1300.00")),
                new TransactionMessage("tx-4", 4L, 3L, new BigDecimal("200.00")),
                new TransactionMessage("tx-5", 3L, 1L, new BigDecimal("120.75")),
                new TransactionMessage("tx-6", 999L, 1L, new BigDecimal("10.00")),
                new TransactionMessage("tx-7", 1L, 3L, new BigDecimal("400.20"))
        );

        messages.forEach(consumer::consume);

        BigDecimal waldorfBalance = userRepository.findById(1L)
                .orElseThrow(() -> new IllegalStateException("waldorf user missing"))
                .getBalance();

        assertThat(waldorfBalance).isEqualByComparingTo(new BigDecimal("820.55"));
        assertThat(transactionRecordRepository.count()).isEqualTo(5);

        System.out.println("Waldorf final balance (floor): " + waldorfBalance.setScale(0, RoundingMode.DOWN));
    }
}
