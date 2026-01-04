public class Client {

    private final int creditScore;

    public Client(int creditScore) {
        this.creditScore = creditScore;
    }

    public boolean isEligibleForLoan() {
        return creditScore >= 600;
    }
}
