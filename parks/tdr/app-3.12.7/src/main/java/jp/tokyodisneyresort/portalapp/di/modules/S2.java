package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvidePlayTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S2 implements p022b7.d<p296w8.L3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f37992b;

    public S2(E2 e10, p139k7.b<Q7.f> bVar) {
        this.f37991a = e10;
        this.f37992b = bVar;
    }

    public static S2 a(E2 e10, p139k7.b<Q7.f> bVar) {
        return new S2(e10, bVar);
    }

    public static p296w8.L3 c(E2 e10, Q7.f fVar) {
        return (p296w8.L3) p022b7.g.e(e10.n(fVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.L3 get() {
        return c(this.f37991a, this.f37992b.get());
    }
}
