package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule_ProvidePlayTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3848u4 implements p022b7.d<p296w8.D3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3830s4 f38317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f38318b;

    public C3848u4(C3830s4 c3830s4, p139k7.b<Q7.f> bVar) {
        this.f38317a = c3830s4;
        this.f38318b = bVar;
    }

    public static C3848u4 a(C3830s4 c3830s4, p139k7.b<Q7.f> bVar) {
        return new C3848u4(c3830s4, bVar);
    }

    public static p296w8.D3 c(C3830s4 c3830s4, Q7.f fVar) {
        return (p296w8.D3) p022b7.g.e(c3830s4.b(fVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.D3 get() {
        return c(this.f38317a, this.f38318b.get());
    }
}
