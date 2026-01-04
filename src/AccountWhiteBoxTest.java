import static org.junit.Assert.*;
import org.junit.Test;

public class AccountWhiteBoxTest {

    // D1: status == Closed
    @Test
    public void testWithdrawClosed() {
        Account acc = new Account(500, "Closed");
        assertFalse(acc.withdraw(100));
    }

    // D1: status == Suspended
    @Test
    public void testWithdrawSuspended() {
        Account acc = new Account(500, "Suspended");
        assertFalse(acc.withdraw(100));
    }

    // D2: amount > balance
    @Test
    public void testWithdrawOverBalance() {
        Account acc = new Account(200, "Verified");
        assertFalse(acc.withdraw(300));
    }

    // D2: amount <= balance
    @Test
    public void testWithdrawValid() {
        Account acc = new Account(500, "Verified");
        assertTrue(acc.withdraw(200));
        assertEquals(300, acc.getBalance(), 0.001);
    }
}
