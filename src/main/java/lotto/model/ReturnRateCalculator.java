package lotto.model;

public class ReturnRateCalculator {

    private static final int RATE = 100;

    private final float returnRate;

    public ReturnRateCalculator(final int totalReturn, final int purchasePrice) {
        this.returnRate = calculateReturnRate(totalReturn, purchasePrice);
    }

    private float calculateReturnRate(final int totalReturn, final int purchasePrice) {
        return ((float) totalReturn / purchasePrice) * RATE;
    }

    public float getReturnRate() {
        return returnRate;
    }
}
