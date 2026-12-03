package net.tilialacus.day01;

import net.tilialacus.Day;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Supplier;

public class Day01 implements Day {

    public static final Function<Map.Entry<Long, AtomicInteger>, Integer> asInt = a -> a.getValue().intValue();

    @Override
    public Object part1(String input) {
        var map = prepareInput(input);

        return map.entrySet().stream()
                .sorted(Comparator.comparing(asInt).reversed())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a,b) -> a*b);
    }

    @Override
    public Object part2(String input) {
        var map = prepareInput(input);

        Function<Map.Entry<Long, AtomicInteger>, Integer> entryIntegerFunction = a -> a.getValue().intValue();
        return map.entrySet().stream()
                .sorted(Comparator.comparing(entryIntegerFunction))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a,b) -> a*b);
    }

    private static HashMap<Long, AtomicInteger> prepareInput(String input) {
        var map = new HashMap<Long, AtomicInteger>();
        Arrays.stream(input.split("\n"))
                .toList().stream()
                .mapToLong(Long::parseLong)
                .forEach( value -> map
                        .computeIfAbsent(value, supplier(AtomicInteger::new))
                        .incrementAndGet()
                );
        return map;
    }

    private static <K, T> Function<K, T> supplier(Supplier<T> producer) {
        return (_) -> producer.get();
    }
}
