import static org.junit.Assert.*;
import org.junit.Test;

public class AccountBlackBoxTest {

    @Test
    public void testDepositNegativeAmount() {
        Account acc = new Account(500, "Verified");
        assertFalse(acc.deposit(-100));
    }

    @Test
    public void testDepositZeroAmount() {
        Account acc = new Account(500, "Verified");
        assertFalse(acc.deposit(0));
    }

    @Test
    public void testDepositValid() {
        Account acc = new Account(500, "Verified");
        assertTrue(acc.deposit(200));
        assertEquals(700, acc.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawOverdraft() {
        Account acc = new Account(300, "Verified");
        assertFalse(acc.withdraw(500));
    }
}





