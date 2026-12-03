package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: Tvc2WebViewScreenModule_ProvideTvc2WebViewActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L7 implements p015f7.d<x8.O3> {
    private final J7 a;
    private final p042o7.b<Z7.e> b;

    public L7(J7 j9, p042o7.b<Z7.e> bVar) {
        this.a = j9;
        this.b = bVar;
    }

    public static L7 a(J7 j9, p042o7.b<Z7.e> bVar) {
        return new L7(j9, bVar);
    }

    public static x8.O3 c(J7 j9, Z7.e eVar) {
        return (x8.O3) p015f7.g.e(j9.b(eVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.O3 get() {
        return c(this.a, this.b.get());
    }
}
