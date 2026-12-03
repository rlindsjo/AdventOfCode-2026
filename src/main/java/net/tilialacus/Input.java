package net.tilialacus;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

public final class Input {
    private Input() {
    }

    public static String forDay(int day) {
        return resource("input/day%02d.txt".formatted(day));
    }

    public static String example(int day) {
        return resource(exampleName(day, null));
    }

    public static String example(int day, String suffix) {
        return resource(exampleName(day, suffix));
    }

    public static boolean hasExample(int day) {
        return hasResource(exampleName(day, null));
    }

    public static boolean hasExample(int day, String suffix) {
        return hasResource(exampleName(day, suffix));
    }

    private static String exampleName(int day, String suffix) {
        return suffix == null
                ? "example/day%02d.txt".formatted(day)
                : "example/day%02d-%s.txt".formatted(day, suffix);
    }

    public static boolean hasResource(String name) {
        return Input.class.getClassLoader().getResource(name) != null;
    }

    public static String resource(String name) {
        try (InputStream in = Input.class.getClassLoader().getResourceAsStream(name)) {
            if (in == null) {
                throw new IllegalArgumentException("Missing resource: " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
