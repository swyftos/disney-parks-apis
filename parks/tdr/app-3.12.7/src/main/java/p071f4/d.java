package p071f4;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class d<T> {
    public static <T> d<T> e(T t10) {
        return new a(null, t10, e.DEFAULT, null);
    }

    public static <T> d<T> f(T t10, f fVar) {
        return new a(null, t10, e.DEFAULT, fVar);
    }

    public static <T> d<T> g(T t10) {
        return new a(null, t10, e.VERY_LOW, null);
    }

    public static <T> d<T> h(T t10) {
        return new a(null, t10, e.HIGHEST, null);
    }

    public abstract Integer a();

    public abstract T b();

    public abstract e c();

    public abstract f d();
}
