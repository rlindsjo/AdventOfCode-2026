package net.tilialacus.day02;

import net.tilialacus.Input;
import net.tilialacus.day02.Day02;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class Day02Test {
    private static final int DAY = 2;

    private final Day02 day = new Day02();

    @Test
    void part1Example() {
        assertEquals(16, day.part1("obbvb"));
        assertEquals(11, day.part1("roygbv"));
        assertEquals(30, day.part1("vbgyor"));
        assertEquals(35, day.part1("vvvvvv"));
    }

    @Test
    void part2Example() {
        assertEquals(32, day.part2("rybryb"));
        assertEquals(33, day.part2("vrvbvg"));
        assertEquals(55, day.part2("groovyyoyo"));
        assertEquals(103, day.part2("roygbvroygbvroygbv"));
    }
}
