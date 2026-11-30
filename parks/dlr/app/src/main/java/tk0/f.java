package tk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f<T> implements e<T>, sk0.a<T> {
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
