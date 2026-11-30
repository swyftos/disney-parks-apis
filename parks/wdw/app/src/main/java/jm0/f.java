package jm0;

/* JADX INFO: loaded from: classes31.dex */
public final class f<T> implements e<T>, im0.a<T> {
    private static final f<Object> b = new f<>(null);
    private final T a;

    private f(T t) {
        this.a = t;
    }

    public static <T> e<T> a(T t) {
        return new f(i.c(t, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public T get() {
        return this.a;
    }
}
