package lotto.controller;

import java.util.List;
import java.util.function.Supplier;
import lotto.model.Lotto;
import lotto.model.parser.NumberParser;
import lotto.model.parser.PurchasePriceParser;
import lotto.model.validator.LottoNumberValidator;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        int purchasePrice = getPurchasePrice();
        List<Lotto> lottos = lottoService.generateLottos(purchasePrice);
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
}
