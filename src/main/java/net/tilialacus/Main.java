package net.tilialacus;

import java.util.List;
import java.util.stream.IntStream;

public class Main {
    static void main(String[] args) {
        List<Integer> days = args.length > 0
                ? List.of(Integer.parseInt(args[0]))
                : IntStream.rangeClosed(1, 25).boxed().toList();
        for (int day : days) {
            Day solution = load(day);
            if (solution == null) {
                if (args.length > 0) {
                    IO.println("Day %d is not implemented".formatted(day));
                }
                continue;
            }
            String input;
            try {
                input = Input.forDay(day);
            } catch (IllegalArgumentException e) {
                IO.println("Day %d: no input, put it in src/main/resources/input/day%02d.txt".formatted(day, day));
                continue;
            }
            run(day, 1, () -> solution.part1(input));
            run(day, 2, () -> solution.part2(input));
        }
    }

    private static void run(int day, int part, java.util.function.Supplier<Object> solver) {
        long start = System.nanoTime();
        Object answer = solver.get();
        long ms = (System.nanoTime() - start) / 1_000_000;
        IO.println("Day %02d part %d: %s (%d ms)".formatted(day, part, answer, ms));
    }

    private static Day load(int day) {
        String name = "net.tilialacus.day%02d.Day%02d".formatted(day, day);
        try {
            return (Day) Class.forName(name).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            return null;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create " + name, e);
        }
    }
}
