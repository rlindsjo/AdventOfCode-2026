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
    void part1Example() {
        assumeTrue(Input.hasExample(DAY), "No example file for day " + DAY);
        assertEquals(186276L, day.part1(Input.example(DAY)));
    }

    @Test
    void part2Example() {
        assumeTrue(Input.hasExample(DAY), "No example file for day " + DAY);
        assertEquals(193050L, day.part2(Input.example(DAY)));
    }
}
