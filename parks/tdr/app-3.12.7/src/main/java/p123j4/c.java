package p123j4;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<Object> f37594b = new c<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f37595a;

    private c(T t10) {
        this.f37595a = t10;
    }

    public static <T> b<T> a(T t10) {
        return new c(d.c(t10, "instance cannot be null"));
    }

    @Override // p139k7.b
    public T get() {
        return this.f37595a;
    }
}
