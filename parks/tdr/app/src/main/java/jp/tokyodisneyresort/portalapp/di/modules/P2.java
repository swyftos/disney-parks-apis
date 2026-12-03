package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideOthersTabScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P2 implements p015f7.d<androidx.lifecycle.I> {
    private final C2 a;
    private final p042o7.b<w8.d> b;

    public P2(C2 c2, p042o7.b<w8.d> bVar) {
        this.a = c2;
        this.b = bVar;
    }

    public static P2 a(C2 c2, p042o7.b<w8.d> bVar) {
        return new P2(c2, bVar);
    }

    public static androidx.lifecycle.I c(C2 c2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c2.m(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
