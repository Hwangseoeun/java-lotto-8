package lotto.model;

public class BonusNumber {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final int value;

    public BonusNumber(final int number) {
        validateNumberRange(number);

        this.value = number;
    }

    private void validateNumberRange(final int number) {
        if(number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 " + MIN_NUMBER +  " ~ " + MAX_NUMBER + " 사이의 숫자만 가능해요.");
        }
    }

    public int getValue() {
        return value;
    }
}
