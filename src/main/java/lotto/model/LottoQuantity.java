package lotto.model;

public class LottoQuantity {

    private static final int LOTTO_PRICE = 1000;

    private final int value;

    public LottoQuantity(final int purchasePrice) {
        this.value = calculateQuantity(purchasePrice);
    }

    private int calculateQuantity(final int purchasePrice) {
        return purchasePrice / LOTTO_PRICE;
    }

    public int getValue() {
        return value;
    }
}
