package p022b7;

import Y6.a;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e<T> implements d<T>, a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e<Object> f22761b = new e<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f22762a;

    private e(T t10) {
        this.f22762a = t10;
    }

    public static <T> d<T> a(T t10) {
        return new e(g.c(t10, "instance cannot be null"));
    }

    @Override // p139k7.b
    public T get() {
        return this.f22762a;
    }
}
