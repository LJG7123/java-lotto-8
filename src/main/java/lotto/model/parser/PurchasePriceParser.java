package lotto.model.parser;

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
            throw new IllegalArgumentException("[ERROR] 입력이 숫자가 아닙니다.");
        }
    }

    private static void validate(int price) {
        if (price < 1000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이여야 합니다.");
        }
        if (price % PRICE_UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
