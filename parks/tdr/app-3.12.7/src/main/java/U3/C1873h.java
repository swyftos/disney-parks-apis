package U3;

import android.content.Context;

/* JADX INFO: renamed from: U3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBundlerOkHttpClientFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C1873h implements p022b7.d<p221qb.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f11685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<W3.c> f11686c;

    public C1873h(C1870e c1870e, p139k7.b<Context> bVar, p139k7.b<W3.c> bVar2) {
        this.f11684a = c1870e;
        this.f11685b = bVar;
        this.f11686c = bVar2;
    }

    public static C1873h a(C1870e c1870e, p139k7.b<Context> bVar, p139k7.b<W3.c> bVar2) {
        return new C1873h(c1870e, bVar, bVar2);
    }

    public static p221qb.z c(C1870e c1870e, Context context, W3.c cVar) {
        return (p221qb.z) p022b7.g.e(c1870e.c(context, cVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p221qb.z get() {
        return c(this.f11684a, this.f11685b.get(), this.f11686c.get());
    }
}
