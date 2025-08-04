package sqa.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.CountWordClumps;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;

public class CountWordClumpsTest {

    @ParameterizedTest(name = "Test case {index}: Input={0}, Expected={1}")
    @MethodSource("provideTestCases")
    public void testCountClumps(int[] input, int expected) {
        assertEquals(expected, CountWordClumps.countClumps(input));
    }

    private static Stream<Arguments> provideTestCases() {
        return Stream.of(

            Arguments.of(null, 0),
            Arguments.of(new int[] {}, 0),
            Arguments.of(new int[] {1, 2, 3}, 0),
            Arguments.of(new int[] {1, 1, 2}, 1),
            Arguments.of(new int[] {3, 3, 3}, 1)
            
        	
        );
    }
}