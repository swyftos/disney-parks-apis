package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderModule_ProvideMobileOrderScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1707h3 implements p015f7.d<androidx.lifecycle.I> {
    private final C1680e3 a;
    private final p042o7.b<w8.d> b;

    public C1707h3(C1680e3 c1680e3, p042o7.b<w8.d> bVar) {
        this.a = c1680e3;
        this.b = bVar;
    }

    public static C1707h3 a(C1680e3 c1680e3, p042o7.b<w8.d> bVar) {
        return new C1707h3(c1680e3, bVar);
    }

    public static androidx.lifecycle.I c(C1680e3 c1680e3, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1680e3.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
