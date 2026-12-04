package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: BrazeRoutingScreenModule_ProvideBrazeRoutingScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J0 implements p015f7.d<androidx.lifecycle.I> {
    private final H0 a;
    private final p042o7.b<w8.d> b;

    public J0(H0 h0, p042o7.b<w8.d> bVar) {
        this.a = h0;
        this.b = bVar;
    }

    public static J0 a(H0 h0, p042o7.b<w8.d> bVar) {
        return new J0(h0, bVar);
    }

    public static androidx.lifecycle.I c(H0 h0, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(h0.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
