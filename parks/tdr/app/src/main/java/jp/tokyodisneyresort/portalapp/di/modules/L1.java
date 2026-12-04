package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: FacilityDetailScreenModule_ProvideFacilityDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L1 implements p015f7.d<androidx.lifecycle.I> {
    private final B1 a;
    private final p042o7.b<w8.d> b;

    public L1(B1 b1, p042o7.b<w8.d> bVar) {
        this.a = b1;
        this.b = bVar;
    }

    public static L1 a(B1 b1, p042o7.b<w8.d> bVar) {
        return new L1(b1, bVar);
    }

    public static androidx.lifecycle.I c(B1 b1, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(b1.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
