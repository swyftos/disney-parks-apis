package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PushLoadingScreenModule_ProvidePushLoadingScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V5 implements p022b7.d<p296w8.T3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U5 f38034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Y7.e> f38035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p049d8.n> f38036c;

    public V5(U5 u10, p139k7.b<Y7.e> bVar, p139k7.b<p049d8.n> bVar2) {
        this.f38034a = u10;
        this.f38035b = bVar;
        this.f38036c = bVar2;
    }

    public static V5 a(U5 u10, p139k7.b<Y7.e> bVar, p139k7.b<p049d8.n> bVar2) {
        return new V5(u10, bVar, bVar2);
    }

    public static p296w8.T3 c(U5 u10, Y7.e eVar, p049d8.n nVar) {
        return (p296w8.T3) p022b7.g.e(u10.a(eVar, nVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.T3 get() {
        return c(this.f38034a, this.f38035b.get(), this.f38036c.get());
    }
}
