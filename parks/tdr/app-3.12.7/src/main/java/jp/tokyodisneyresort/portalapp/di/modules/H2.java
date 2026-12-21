package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideBuyTabScreenDelegateFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H2 implements p022b7.d<p193o9.u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p193o9.F> f37856b;

    public H2(E2 e10, p139k7.b<p193o9.F> bVar) {
        this.f37855a = e10;
        this.f37856b = bVar;
    }

    public static H2 a(E2 e10, p139k7.b<p193o9.F> bVar) {
        return new H2(e10, bVar);
    }

    public static p193o9.u c(E2 e10, p193o9.F f10) {
        return (p193o9.u) p022b7.g.e(e10.c(f10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p193o9.u get() {
        return c(this.f37855a, this.f37856b.get());
    }
}
