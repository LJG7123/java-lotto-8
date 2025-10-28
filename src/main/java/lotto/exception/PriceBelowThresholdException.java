package lotto.exception;

public class PriceBelowThresholdException extends BaseException {
    private static final String MESSAGE = "구입 금액은 1,000원 이상이어야 합니다.";

    public PriceBelowThresholdException() {
        super(MESSAGE);
    }
}
