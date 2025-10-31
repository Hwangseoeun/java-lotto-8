package lotto.controller;

import lotto.model.BonusNumber;
import lotto.model.Lotto;
import lotto.model.LottoQuantity;
import lotto.model.Lottos;
import lotto.model.PurchasePrice;
import lotto.model.Rank;
import lotto.model.ReturnRate;
import lotto.model.WinningRankCounter;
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
        final BonusNumber bonusNumber = getBonusNumber(winningLotto);

        final WinningRankCounter winningRankCounter = new WinningRankCounter();
        judgeRank(winningRankCounter, lottos, winningLotto, bonusNumber);
        outputView.outputWinningResult(winningRankCounter);

        final int totalReturn = winningRankCounter.calculateReturn();
        final ReturnRate returnRate = new ReturnRate(totalReturn, purchasePrice.getValue());
        outputView.outputReturnRate(returnRate);
    }

    private PurchasePrice getPurchasePrice() {
        while(true) {
            try {
                return inputView.inputPurchasePrice();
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
                return inputView.inputWinningLotto();
            }
            catch (IllegalArgumentException e) {
                outputView.outputExceptionMessage(e);
            }
        }
    }

    private BonusNumber getBonusNumber(final Lotto winningLotto) {
        while(true) {
            try {
                final BonusNumber bonusNumber = inputView.inputWinningBonusNumber();
                winningLotto.validateBonusNumber(bonusNumber);

                return bonusNumber;
            }
            catch (IllegalArgumentException e) {
                outputView.outputExceptionMessage(e);
            }
        }
    }

    private void judgeRank(final WinningRankCounter winningRankCounter, final Lottos lottos, final Lotto winningLotto, final BonusNumber bonusNumber) {
        for(Lotto buyingLotto : lottos.getValue()) {
            final boolean isMatchedBonusNumber = buyingLotto.isMatchedBonusNumber(bonusNumber);
            final int matchedNumbersCount = buyingLotto.countMatchedNumbers(winningLotto);

            final Rank rank = Rank.of(matchedNumbersCount, isMatchedBonusNumber);
            winningRankCounter.increase(rank);
        }
    }
}
