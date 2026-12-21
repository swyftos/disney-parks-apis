package A2;

/* JADX INFO: compiled from: LottieValueCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f126a = new b<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p212q2.a<?, ?> f127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected T f128c;

    public c(T t10) {
        this.f128c = t10;
    }

    public T a(b<T> bVar) {
        return this.f128c;
    }

    public final T b(float f10, float f11, T t10, T t11, float f12, float f13, float f14) {
        return a(this.f126a.a(f10, f11, t10, t11, f12, f13, f14));
    }

    public final void c(p212q2.a<?, ?> aVar) {
        this.f127b = aVar;
    }
}
