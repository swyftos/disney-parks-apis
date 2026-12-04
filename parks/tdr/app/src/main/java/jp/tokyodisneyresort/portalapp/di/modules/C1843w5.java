package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvidePremierAccessScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1843w5 implements p015f7.d<androidx.lifecycle.I> {
    private final C1673d5 a;
    private final p042o7.b<w8.d> b;

    public C1843w5(C1673d5 c1673d5, p042o7.b<w8.d> bVar) {
        this.a = c1673d5;
        this.b = bVar;
    }

    public static C1843w5 a(C1673d5 c1673d5, p042o7.b<w8.d> bVar) {
        return new C1843w5(c1673d5, bVar);
    }

    public static androidx.lifecycle.I c(C1673d5 c1673d5, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1673d5.g(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
