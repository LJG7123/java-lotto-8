package lotto.view;

import java.util.List;
import lotto.model.Lotto;

public class OutputView {
    private static final String LOTTOS_COUNT_MESSAGE = "개를 구매했습니다.";

    public void printLottoNumbers(List<Lotto> lottos) {
        System.out.println(lottos.size() + LOTTOS_COUNT_MESSAGE);
        lottos.forEach(lotto -> System.out.println(lotto.toString()));
        printBlankLine();
    }

    public void printErrorMessage(IllegalArgumentException e) {
        System.out.println(e.getMessage());
        printBlankLine();
    }

    private void printBlankLine() {
        System.out.println();
    }
}
