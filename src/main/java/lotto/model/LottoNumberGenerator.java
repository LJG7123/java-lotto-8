package lotto.model;

import static lotto.constant.LottoConstants.LOTTO_NUMBERS_SIZE;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class LottoNumberGenerator {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    public static List<Integer> generate() {
        return Randoms
                .pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_NUMBERS_SIZE)
                .stream()
                .sorted()
                .toList();
    }
}
