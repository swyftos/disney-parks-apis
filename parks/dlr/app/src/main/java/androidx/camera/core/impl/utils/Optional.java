package androidx.camera.core.impl.utils;

import java.io.Serializable;
import x4.j;
import x4.l;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    Optional() {
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t5) {
        return t5 == null ? absent() : new Present(t5);
    }

    public static <T> Optional<T> of(T t5) {
        return new Present(j.j(t5));
    }

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(T t5);

    public abstract T or(l<? extends T> lVar);

    public abstract T orNull();

    public abstract String toString();
}
