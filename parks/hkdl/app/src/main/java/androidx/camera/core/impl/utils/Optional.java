package androidx.camera.core.impl.utils;

import java.io.Serializable;
import t4.j;
import t4.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    Optional() {
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t6) {
        return t6 == null ? absent() : new Present(t6);
    }

    public static <T> Optional<T> of(T t6) {
        return new Present(j.j(t6));
    }

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(T t6);

    public abstract T or(l<? extends T> lVar);

    public abstract T orNull();

    public abstract String toString();
}
