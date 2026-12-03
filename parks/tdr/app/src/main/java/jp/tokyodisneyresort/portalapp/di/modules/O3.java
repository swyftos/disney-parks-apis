package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NewsDetailScreenModule_ProvideNewsDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O3 implements p015f7.d<x8.S2> {
    private final N3 a;
    private final p042o7.b<d8.i> b;

    public O3(N3 n3, p042o7.b<d8.i> bVar) {
        this.a = n3;
        this.b = bVar;
    }

    public static O3 a(N3 n3, p042o7.b<d8.i> bVar) {
        return new O3(n3, bVar);
    }

    public static x8.S2 c(N3 n3, d8.i iVar) {
        return (x8.S2) p015f7.g.e(n3.a(iVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.S2 get() {
        return c(this.a, this.b.get());
    }
}
