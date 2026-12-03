package net.tilialacus.day02;

import net.tilialacus.Day;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

import static net.tilialacus.Util.supplier;

public class Day02 implements Day {

    @Override
    public Object part1(String input) {
        var waypoints = new Waypoints("roygbv");
        input.chars().forEach(waypoints::seek);
        return waypoints.pos();
    }

    @Override
    public Object part2(String input) {
        var waypoints = new Waypoints("roygbv");
        optimize(input.toCharArray())
                .chars()
                .forEach(waypoints::seek);
        return waypoints.pos();
    }

    // Realized that the trick was to rearrange in the order
    // rvbgyo, so first count each letter, then output their number
    // in thi snew order
    private String optimize(char[] input) {
        var map = new HashMap<Character, AtomicInteger>();
        for (char c : input) {
            map
                    .computeIfAbsent(c, supplier(AtomicInteger::new))
                    .incrementAndGet();
        }
        var result = new StringBuilder(input.length);
        for (char c : "rvbgyo".toCharArray()) {
            result.repeat(c, map.computeIfAbsent(c, supplier(AtomicInteger::new)).intValue());
        }
        return result.toString();
    }

    private static class Waypoints {
        private final char[] items;
        int pos = 0;

        public Waypoints(String pattern) {
            items = pattern.toCharArray();
        }

        char next() {
            return items[++pos % items.length];
        }

        int pos() {
            return pos;
        }

        void seek(char c) {
            do {
            } while (next() != c);
        }

        public void seek(int i) {
            seek((char) i);
        }
    }
}
