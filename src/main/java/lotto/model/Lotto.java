package lotto.model;

import lotto.generator.RandomLottoNumbersGenerator;
import lotto.generator.RandomNumberGenerator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int NUMBER_COUNT = 6;

    private final List<Integer> numbers;

    public Lotto(final List<Integer> numbers) {
        validateNumberRange(numbers);
        validateNumberCount(numbers);
        sortNumbers(numbers);

        this.numbers = numbers;
    }

    private void validateNumberRange(final List<Integer> numbers) {
        for(int number : numbers) {
            if(number < MIN_NUMBER || number > MAX_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN_NUMBER +  " ~ " + MAX_NUMBER + " 사이의 숫자만 가능해요.");
            }
        }
    }

    private void validateNumberCount(final List<Integer> numbers) {
        final Set<Integer> setNumbers = new HashSet<>(numbers);

        if (setNumbers.size() != NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되면 안되며 번호는 " + NUMBER_COUNT + "개여야 해요.");
        }
    }

    private void sortNumbers(final List<Integer> numbers) {
        numbers.sort(Integer::compareTo);
    }

    public static Lotto generate() {
        final RandomNumberGenerator randomNumberGenerator = new RandomLottoNumbersGenerator();
        final List<Integer> numbers = randomNumberGenerator.pickRandomLottoNumbers(RandomNumberGenerator.MIN_RANDOM_NUMBER, RandomNumberGenerator.MAX_RANDOM_NUMBER, RandomNumberGenerator.NUMBER_COUNT);

        return new Lotto(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public void validateBonusNumber(final BonusNumber bonusNumber) {
        if(numbers.contains(bonusNumber.getValue())) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호와 중복되는 숫자는 입력할 수 없어요.");
        }
    }

    public int countMatchedNumbers(final Lotto buyingLotto) {
        final List<Integer> buyingLottoNumbers = buyingLotto.getNumbers();
        buyingLottoNumbers.retainAll(numbers);

        return buyingLottoNumbers.size();
    }

    public boolean isMatchedBonusNumber(final BonusNumber bonusNumber) {
        return numbers.contains(bonusNumber.getValue());
    }
}
