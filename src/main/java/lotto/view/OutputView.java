package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoQuantity;
import lotto.model.Lottos;

public class OutputView {

    public void outputExceptionMessage(final IllegalArgumentException e) {
        System.out.println(e.getMessage());
        System.out.println();
    }

    public void outputLottos(final LottoQuantity lottoQuantity, final Lottos lottos) {
        System.out.println(lottoQuantity.getValue() + OutputGuideMessage.OUTPUT_LOTTO_QUANTITY_GUIDE_MESSAGE.getMessage());

        for(Lotto lotto : lottos.getValue()) {
            System.out.println(lotto.getNumbers());
        }

        System.out.println();
    }
}
