package net.tilialacus;

/// One day's puzzle. Implementations live in `net.tilialacus.dayNN.DayNN`
/// and need a public no-arg constructor so [Main] can find them.
public interface Day {
    Object part1(String input);

    Object part2(String input);
}
