package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.BonusNumber;
import lotto.model.Lotto;
import lotto.model.PurchasePrice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    private static final String NUMBER_SEPARATOR_PATTERN = ",";
    private static final String NUMBER_PATTERN = "0-9";

    public PurchasePrice inputPurchasePrice() {
        System.out.println(InputGuideMessage.INPUT_PURCHASE_PRICE_GUIDE_MESSAGE.getMessage());
        final int price = Integer.parseInt(Console.readLine());
        System.out.println();

        return new PurchasePrice(price);
    }

    public Lotto inputWinningLotto() {
        System.out.println(InputGuideMessage.INPUT_WINNING_LOTTO_NUMBER_GUIDE_MESSAGE.getMessage());
        final String numbers = Console.readLine();
        System.out.println();

        validateWinningLottoNumberSeparator(numbers);

        final List<Integer> lottoNumbers = Arrays.stream(numbers.split(NUMBER_SEPARATOR_PATTERN))
            .map(Integer::parseInt)
            .collect(Collectors.toList());

        return new Lotto(lottoNumbers);
    }

    private void validateWinningLottoNumberSeparator(final String numbers) {
        String pattern = "^[" + NUMBER_PATTERN + "]+(" + NUMBER_SEPARATOR_PATTERN + "[" + NUMBER_PATTERN + "]+)*$";

        if(!numbers.matches(pattern)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + NUMBER_SEPARATOR_PATTERN + "를 기준으로 구분해야 해요.");
        }
    }

    public BonusNumber inputWinningBonusNumber() {
        System.out.println(InputGuideMessage.INPUT_WINNING_BONUS_NUMBER_GUIDE_MESSAGE.getMessage());
        final int numbers = Integer.parseInt(Console.readLine());
        System.out.println();

        return new BonusNumber(numbers);
    }
}
