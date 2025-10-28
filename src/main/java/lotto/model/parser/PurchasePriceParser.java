package lotto.model.parser;

import lotto.exception.NotNumberException;
import lotto.exception.PriceBelowThresholdException;
import lotto.exception.PriceNotUnitException;

public class PurchasePriceParser {
    public static final int PRICE_UNIT = 1_000;

    public static int parse(String input) {
        int price = parseInteger(input);
        validate(price);
        return price;
    }

    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new NotNumberException();
        }
    }

    private static void validate(int price) {
        if (price < 1000) {
            throw new PriceBelowThresholdException();
        }
        if (price % PRICE_UNIT != 0) {
            throw new PriceNotUnitException();
        }
    }
}
