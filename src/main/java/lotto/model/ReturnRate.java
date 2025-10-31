package lotto.model;

public class ReturnRate {

    private static final int RATE = 100;

    private final float returnRate;

    public ReturnRate(final int totalReturn, final PurchasePrice purchasePrice) {
        this.returnRate = calculateReturnRate(totalReturn, purchasePrice.getValue());
    }

    private float calculateReturnRate(final int totalReturn, final int purchasePrice) {
        return ((float) totalReturn / purchasePrice) * RATE;
    }

    public float getReturnRate() {
        return returnRate;
    }
}
