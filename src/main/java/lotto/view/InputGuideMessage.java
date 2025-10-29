package lotto.view;

public enum InputGuideMessage {

    INPUT_PURCHASE_PRICE_GUIDE_MESSAGE("구입금액을 입력해 주세요."),
    ;

    private final String message;

    InputGuideMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
