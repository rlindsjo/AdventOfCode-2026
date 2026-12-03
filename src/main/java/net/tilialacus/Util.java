package net.tilialacus;

import java.util.function.Function;
import java.util.function.Supplier;

public class Util {
    public static <K, T> Function<K, T> supplier(Supplier<T> producer) {
        return (_) -> producer.get();
    }

}
