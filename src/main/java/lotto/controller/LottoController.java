package lotto.controller;

import lotto.model.LottoQuantity;
import lotto.model.PurchasePrice;
import lotto.view.InputView;
import lotto.view.OutputView;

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
    }

    public PurchasePrice getPurchasePrice() {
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
}
