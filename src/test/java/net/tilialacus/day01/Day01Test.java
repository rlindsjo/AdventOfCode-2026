package net.tilialacus.day01;

import net.tilialacus.Input;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class Day01Test {
    private static final int DAY = 1;

    private final Day01 day = new Day01();

    @Test
    @Disabled("Fill in the expected answer")
    void part1Example() {
        assumeTrue(Input.hasExample(DAY), "No example file for day " + DAY);
        assertEquals(null, day.part1(Input.example(DAY)));
    }

    @Test
    @Disabled("Fill in the expected answer")
    void part2Example() {
        assumeTrue(Input.hasExample(DAY), "No example file for day " + DAY);
        assertEquals(null, day.part2(Input.example(DAY)));
    }
}
