package lotto.controller;

import lotto.model.LottoQuantity;
import lotto.model.PurchasePrice;
import lotto.view.InputView;

public class LottoController {

    private final InputView inputView;

    public LottoController(final InputView inputView) {
        this.inputView = inputView;
    }

    public void startLottoMachine() {
        final PurchasePrice purchasePrice = getPurchasePrice();
        final LottoQuantity lottoQuantity = new LottoQuantity(purchasePrice.getValue());
    }

    public PurchasePrice getPurchasePrice() {
        return inputView.inputPurchasePrice();
    }
}
