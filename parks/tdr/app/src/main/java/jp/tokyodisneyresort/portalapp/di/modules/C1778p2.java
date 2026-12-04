package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GoodsBarcodeScanScreenModule_ProvideGoodsBarcodeScanScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1778p2 implements p015f7.d<androidx.lifecycle.I> {
    private final C1751m2 a;
    private final p042o7.b<w8.d> b;

    public C1778p2(C1751m2 c1751m2, p042o7.b<w8.d> bVar) {
        this.a = c1751m2;
        this.b = bVar;
    }

    public static C1778p2 a(C1751m2 c1751m2, p042o7.b<w8.d> bVar) {
        return new C1778p2(c1751m2, bVar);
    }

    public static androidx.lifecycle.I c(C1751m2 c1751m2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1751m2.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
