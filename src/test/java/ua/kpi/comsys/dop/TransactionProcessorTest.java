package ua.kpi.comsys.dop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionProcessorTest {

    private TransactionProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new TransactionProcessor();
    }

    @Test
    void process_ValidDeposit_ReturnsFormattedTextBlock() {
        Transaction deposit = new Deposit("UA123456789", new BigDecimal("1500.50"));

        String expected = """
                Transaction Type: DEPOSIT
                Account: UA123456789
                Amount: USD 1500.50""";

        assertEquals(expected, processor.process(deposit));
    }

    @Test
    void process_ValidWithdrawal_ReturnsFormattedTextBlock() {
        Transaction withdrawal = new Withdrawal("UA123456789", new BigDecimal("250.00"), "Groceries");

        String expected = """
                Transaction Type: WITHDRAWAL
                Account: UA123456789
                Category: Groceries
                Amount: USD 250.00""";

        assertEquals(expected, processor.process(withdrawal));
    }

    @Test
    void process_ValidTransfer_ReturnsFormattedTextBlock() {
        Transaction transfer = new Transfer("UA111111", "UA222222", new BigDecimal("500"));

        String expected = """
                Transaction Type: TRANSFER
                From: UA111111
                To: UA222222
                Amount: USD 500""";

        assertEquals(expected, processor.process(transfer));
    }

    @Test
    void process_NullTransaction_ThrowsIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> processor.process(null)
        );
        assertEquals("Transaction cannot be null", ex.getMessage());
    }

    @Test
    void deposit_InvalidArguments_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Deposit(null, BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("   ", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("UA123", null));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("UA123", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("UA123", new BigDecimal("-10.5")));
    }

    @Test
    void withdrawal_InvalidArguments_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal(null, BigDecimal.TEN, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("", BigDecimal.TEN, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA123", null, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA123", BigDecimal.ZERO, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA123", new BigDecimal("-1"), "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA123", BigDecimal.TEN, null));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA123", BigDecimal.TEN, "  "));
    }

    @Test
    void transfer_InvalidArguments_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Transfer(null, "UA222", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer(" ", "UA222", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA111", null, BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA111", "", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA111", "UA222", null));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA111", "UA222", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA111", "UA222", new BigDecimal("-50")));
    }
}