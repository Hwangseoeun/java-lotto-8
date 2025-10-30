package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.PurchasePrice;

public class InputView {

    public PurchasePrice inputPurchasePrice() {
        System.out.println(InputGuideMessage.INPUT_PURCHASE_PRICE_GUIDE_MESSAGE.getMessage());
        final int price = Integer.parseInt(Console.readLine());
        System.out.println();

        return new PurchasePrice(price);
    }
}
