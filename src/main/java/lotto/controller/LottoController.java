package lotto.controller;

import static lotto.constant.LottoConstants.PRICE_UNIT;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import lotto.model.Lotto;
import lotto.model.LottoNumberGenerator;
import lotto.model.parser.NumberParser;
import lotto.model.parser.PurchasePriceParser;
import lotto.model.validator.LottoNumberValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int purchasePrice = getPurchasePrice();
        List<Lotto> lottos = generateLottos(purchasePrice);
        outputView.printLottoNumbers(lottos);

        List<Integer> winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber(winningNumbers);
    }

    private int getPurchasePrice() {
        return repeatUntilSuccess(() -> {
            String input = inputView.getPurchasePrice();

            return PurchasePriceParser.parse(input);
        });
    }

    private List<Integer> getWinningNumbers() {
        return repeatUntilSuccess(() -> {
            String input = inputView.getWinningNumbers();
            List<Integer> numbers = NumberParser.parseNumbers(input);
            LottoNumberValidator.validateNumbers(numbers);

            return numbers;
        });
    }

    private int getBonusNumber(List<Integer> winningNumbers) {
        return repeatUntilSuccess(() -> {
            String input = inputView.getBonusNumber();
            int number = NumberParser.parseNumber(input);
            LottoNumberValidator.validateBonusNumber(number, winningNumbers);

            return number;
        });
    }

    private <T> T repeatUntilSuccess(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e);
            }
        }
    }

    private List<Lotto> generateLottos(int price) {
        int lottoCount = price / PRICE_UNIT;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(LottoNumberGenerator.generate());
            lottos.add(lotto);
        }

        return lottos;
    }
}
