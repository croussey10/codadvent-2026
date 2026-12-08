import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LeapYearsTest {
    @ParameterizedTest
    @MethodSource("determineALeapYear")
    void should_return_true_if_is_leap_year(int number, boolean expected) {
        assertEquals(expected, LeapYears.isLeap(number));
    }

    private static Stream<Arguments> determineALeapYear() {
        return Stream.of(
                Arguments.of(4, true),
                Arguments.of(100, false),
                Arguments.of(200, false),
                Arguments.of(212, true),
                Arguments.of(400, true),
                Arguments.of(12, true),
                Arguments.of(512, true)
        );
    }
}
