package lotto.model;

import static lotto.constant.LottoConstants.LOTTO_NUMBERS_SIZE;

import java.util.List;
import lotto.exception.LottoDistinctNumbersException;
import lotto.exception.LottoNumbersSizeException;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateNumbersSize(numbers);
        validateNumbersDistinct(numbers);
    }

    private void validateNumbersSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBERS_SIZE) {
            throw new LottoNumbersSizeException();
        }
    }

    private void validateNumbersDistinct(List<Integer> numbers) {
        List<Integer> distinctNumbers = numbers
                .stream()
                .distinct()
                .toList();

        if (distinctNumbers.size() != LOTTO_NUMBERS_SIZE) {
            throw new LottoDistinctNumbersException();
        }
    }

    // TODO: 추가 기능 구현
    @Override
    public String toString() {
        return numbers.toString();
    }
}
