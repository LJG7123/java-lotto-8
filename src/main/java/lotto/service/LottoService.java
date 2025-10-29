package lotto.service;

import static lotto.constant.LottoConstants.PRICE_UNIT;

import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoNumberGenerator;

public class LottoService {
    public List<Lotto> generateLottos(int price) {
        int lottoCount = price / PRICE_UNIT;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(LottoNumberGenerator.generate());
            lottos.add(lotto);
        }

        return lottos;
    }
}
