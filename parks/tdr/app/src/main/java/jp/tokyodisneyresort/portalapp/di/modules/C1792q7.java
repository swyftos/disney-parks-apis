package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpotLightDetailScreenModule_ProvideSpotLightDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1792q7 implements p015f7.d<androidx.lifecycle.I> {
    private final C1774o7 a;
    private final p042o7.b<w8.d> b;

    public C1792q7(C1774o7 c1774o7, p042o7.b<w8.d> bVar) {
        this.a = c1774o7;
        this.b = bVar;
    }

    public static C1792q7 a(C1774o7 c1774o7, p042o7.b<w8.d> bVar) {
        return new C1792q7(c1774o7, bVar);
    }

    public static androidx.lifecycle.I c(C1774o7 c1774o7, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1774o7.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
