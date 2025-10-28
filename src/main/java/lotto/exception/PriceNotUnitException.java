package lotto.exception;

public class PriceNotUnitException extends BaseException {
    private static final String MESSAGE = "구입 금액은 1,000원 단위여야 합니다.";

    public PriceNotUnitException() {
        super(MESSAGE);
    }
}
