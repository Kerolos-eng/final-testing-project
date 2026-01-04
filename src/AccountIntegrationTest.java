import static org.junit.Assert.*;
import org.junit.Test;

public class AccountIntegrationTest {

    @Test
    public void testDepositFlow() {
        Account acc = new Account(500, "Verified");

        boolean result = acc.deposit(200);

        assertTrue(result);
        assertEquals(700, acc.getBalance(), 0.001);
    }
}
