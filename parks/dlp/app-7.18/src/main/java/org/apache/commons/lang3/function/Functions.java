package org.apache.commons.lang3.function;

import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public final class Functions {
    public static <T, R> Function<T, R> function(Function<T, R> function) {
        return function;
    }

    public static <T, R> R apply(Function<T, R> function, T t) {
        if (function != null) {
            return function.apply(t);
        }
        return null;
    }

    public static <T, R> R applyNonNull(T t, Function<? super T, ? extends R> function) {
        if (t == null) {
            return null;
        }
        Objects.requireNonNull(function, "mapper");
        return function.apply(t);
    }

    public static <T, U, R> R applyNonNull(T t, Function<? super T, ? extends U> function, Function<? super U, ? extends R> function2) {
        return (R) applyNonNull(applyNonNull(t, function), function2);
    }

    public static <T, U, V, R> R applyNonNull(T t, Function<? super T, ? extends U> function, Function<? super U, ? extends V> function2, Function<? super V, ? extends R> function3) {
        return (R) applyNonNull(applyNonNull(applyNonNull(t, function), function2), function3);
    }
}
