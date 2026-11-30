package x80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class c<T> implements b<T> {
    private static final c<Object> b = new c<>(null);
    private final T a;

    private c(T t) {
        this.a = t;
    }

    public static <T> b<T> a(T t) {
        return new c(d.c(t, "instance cannot be null"));
    }

    public T get() {
        return this.a;
    }
}
