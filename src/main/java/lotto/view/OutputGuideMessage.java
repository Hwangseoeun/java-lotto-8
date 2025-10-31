package lotto.view;

public enum OutputGuideMessage {

    OUTPUT_LOTTO_QUANTITY_GUIDE_MESSAGE("개를 구매했습니다."),
    OUTPUT_WINNING_RESULT_GUIDE_MESSAGE("당첨 통계\n---"),
    ;

    private final String message;

    OutputGuideMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
