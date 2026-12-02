package dev.sandbox.ledger.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class LedgerEntryLimitTest {

    private static LedgerEntry entry(String amount) {
        return new LedgerEntry(
                UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(),
                EntryType.DEBIT, new BigDecimal(amount), "test", null, Instant.parse("2026-01-01T00:00:00Z"));
    }

    @Test
    void exceedsALimitBelowItsAmount() {
        assertThat(entry("150.00").exceeds(new BigDecimal("100.00"))).isTrue();
    }

    @Test
    void doesNotExceedALimitAboveItsAmount() {
        assertThat(entry("50.00").exceeds(new BigDecimal("100.00"))).isFalse();
    }
}
