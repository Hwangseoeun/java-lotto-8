package lotto.controller;

import lotto.model.Lotto;
import lotto.model.LottoQuantity;
import lotto.model.Lottos;
import lotto.model.PurchasePrice;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(final InputView inputView, final OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void startLottoMachine() {
        final PurchasePrice purchasePrice = getPurchasePrice();
        final LottoQuantity lottoQuantity = new LottoQuantity(purchasePrice.getValue());

        final Lottos lottos = generateLottos(lottoQuantity);
        outputView.outputLottos(lottoQuantity, lottos);

        final Lotto winningLotto = getWinningLotto();
    }

    private PurchasePrice getPurchasePrice() {
        while(true) {
            try {
                final PurchasePrice purchasePrice = inputView.inputPurchasePrice();
                return purchasePrice;
            }
            catch (IllegalArgumentException e) {
                outputView.outputExceptionMessage(e);
            }
        }
    }

    private Lottos generateLottos(final LottoQuantity lottoQuantity) {
        List<Lotto> lottos = new ArrayList<>();

        for(int i = 0; i<lottoQuantity.getValue(); i++) {
            final Lotto lotto = Lotto.generate();
            lottos.add(lotto);
        }

        return new Lottos(lottos);
    }

    private Lotto getWinningLotto() {
        while(true) {
            try {
                final Lotto winningLotto = inputView.inputWinningLotto();
                return winningLotto;
            }
            catch (IllegalArgumentException e) {
                outputView.outputExceptionMessage(e);
            }
        }
    }
}
