package p015f7;

import c7.a;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class e<T> implements d<T>, a<T> {
    private static final e<Object> b = new e<>(null);
    private final T a;

    private e(T t) {
        this.a = t;
    }

    public static <T> d<T> a(T t) {
        return new e(g.c(t, "instance cannot be null"));
    }

    @Override // p042o7.b
    public T get() {
        return this.a;
    }
}
