package U3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideOneIDSharedPreferencesFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class z implements p022b7.d<W3.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f11719b;

    public z(C1870e c1870e, p139k7.b<Context> bVar) {
        this.f11718a = c1870e;
        this.f11719b = bVar;
    }

    public static z a(C1870e c1870e, p139k7.b<Context> bVar) {
        return new z(c1870e, bVar);
    }

    public static W3.c c(C1870e c1870e, Context context) {
        return (W3.c) p022b7.g.e(c1870e.u(context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public W3.c get() {
        return c(this.f11718a, this.f11719b.get());
    }
}
