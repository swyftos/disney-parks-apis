package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideEatTabScreenDelegateFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L2 implements p022b7.d<p206p9.q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p206p9.H> f37905b;

    public L2(E2 e10, p139k7.b<p206p9.H> bVar) {
        this.f37904a = e10;
        this.f37905b = bVar;
    }

    public static L2 a(E2 e10, p139k7.b<p206p9.H> bVar) {
        return new L2(e10, bVar);
    }

    public static p206p9.q c(E2 e10, p206p9.H h10) {
        return (p206p9.q) p022b7.g.e(e10.g(h10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p206p9.q get() {
        return c(this.f37904a, this.f37905b.get());
    }
}
