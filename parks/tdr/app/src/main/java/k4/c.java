package k4;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<Object> f18001b = new c<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f18002a;

    private c(T t5) {
        this.f18002a = t5;
    }

    public static <T> b<T> a(T t5) {
        return new c(d.c(t5, "instance cannot be null"));
    }

    public T get() {
        return this.f18002a;
    }
}
