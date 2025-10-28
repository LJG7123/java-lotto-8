package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoNumberGenerator;
import lotto.model.parser.PurchasePriceParser;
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
    }

    private int getPurchasePrice() {
        while (true) {
            try {
                String input = inputView.getPurchasePrice();
                return PurchasePriceParser.parse(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> generateLottos(int price) {
        int lottoCount = price / PurchasePriceParser.PRICE_UNIT;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(LottoNumberGenerator.generate());
            lottos.add(lotto);
        }

        return lottos;
    }
}
