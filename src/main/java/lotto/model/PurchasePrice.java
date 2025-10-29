package lotto.model;

public class PurchasePrice {

    private static final int UNIT = 1000;

    private final int value;

    public PurchasePrice(final int price) {
        validate(price);

        this.value = price;
    }

    private void validate(final int price) {
        if(price % UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 " + UNIT + "원 단위로만 가능해요.");
        }
    }

    public int getValue() {
        return value;
    }
}
