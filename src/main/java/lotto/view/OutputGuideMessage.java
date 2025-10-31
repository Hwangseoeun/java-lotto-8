package lotto.view;

public enum OutputGuideMessage {

    OUTPUT_LOTTO_QUANTITY_GUIDE_MESSAGE("개를 구매했습니다."),
    OUTPUT_WINNING_RESULT_GUIDE_MESSAGE("당첨 통계\n---"),
    OUTPUT_RETURN_RATE_GUIDE_MESSAGE("총 수익률은 %.1f%c입니다."),
    ;

    private final String message;

    OutputGuideMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
