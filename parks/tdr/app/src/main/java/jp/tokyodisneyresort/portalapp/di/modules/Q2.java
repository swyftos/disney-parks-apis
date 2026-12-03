package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvidePlayTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q2 implements p015f7.d<x8.l3> {
    private final C2 a;
    private final p042o7.b<T7.f> b;

    public Q2(C2 c2, p042o7.b<T7.f> bVar) {
        this.a = c2;
        this.b = bVar;
    }

    public static Q2 a(C2 c2, p042o7.b<T7.f> bVar) {
        return new Q2(c2, bVar);
    }

    public static x8.l3 c(C2 c2, T7.f fVar) {
        return (x8.l3) p015f7.g.e(c2.n(fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.l3 get() {
        return c(this.a, this.b.get());
    }
}
