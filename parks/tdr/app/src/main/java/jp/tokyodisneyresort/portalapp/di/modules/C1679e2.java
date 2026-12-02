package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunderfulQRScanScreenModule_ProvideFunderfulQRScanScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1679e2 implements p015f7.d<androidx.lifecycle.I> {
    private final C1661c2 a;
    private final p042o7.b<w8.d> b;

    public C1679e2(C1661c2 c1661c2, p042o7.b<w8.d> bVar) {
        this.a = c1661c2;
        this.b = bVar;
    }

    public static C1679e2 a(C1661c2 c1661c2, p042o7.b<w8.d> bVar) {
        return new C1679e2(c1661c2, bVar);
    }

    public static androidx.lifecycle.I c(C1661c2 c1661c2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1661c2.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
