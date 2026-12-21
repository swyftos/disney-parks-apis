package U3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideTrackerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class I implements p022b7.d<p005a4.n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f11645b;

    public I(C1870e c1870e, p139k7.b<Context> bVar) {
        this.f11644a = c1870e;
        this.f11645b = bVar;
    }

    public static I a(C1870e c1870e, p139k7.b<Context> bVar) {
        return new I(c1870e, bVar);
    }

    public static p005a4.n c(C1870e c1870e, Context context) {
        return (p005a4.n) p022b7.g.e(c1870e.D(context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p005a4.n get() {
        return c(this.f11644a, this.f11645b.get());
    }
}
