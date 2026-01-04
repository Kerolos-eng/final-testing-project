import static org.junit.Assert.*;
import org.junit.Test;

public class AccountStateTest {

    @Test
    public void testDepositWhenClosed() {
        Account acc = new Account(500, "Closed");
        assertFalse(acc.deposit(100));
    }

    @Test
    public void testWithdrawWhenSuspended() {
        Account acc = new Account(500, "Suspended");
        assertFalse(acc.withdraw(100));
    }

    @Test
    public void testValidActionsWhenVerified() {
        Account acc = new Account(500, "Verified");
        assertTrue(acc.deposit(100));
        assertTrue(acc.withdraw(200));
    }
}
