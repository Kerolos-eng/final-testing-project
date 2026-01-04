import static org.junit.Assert.*;
import org.junit.Test;

public class ClientTest {

    @Test
    public void testLowCreditScoreRejected() {
        Client c = new Client(300);
        assertFalse(c.isEligibleForLoan());
    }

    @Test
    public void testHighCreditScoreAccepted() {
        Client c = new Client(700);
        assertTrue(c.isEligibleForLoan());
    }
}
