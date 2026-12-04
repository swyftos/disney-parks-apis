package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderConflictScreenModule_ProvideMobileOrderConflictScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1671d3 implements p015f7.d<androidx.lifecycle.I> {
    private final C1653b3 a;
    private final p042o7.b<w8.d> b;

    public C1671d3(C1653b3 c1653b3, p042o7.b<w8.d> bVar) {
        this.a = c1653b3;
        this.b = bVar;
    }

    public static C1671d3 a(C1653b3 c1653b3, p042o7.b<w8.d> bVar) {
        return new C1671d3(c1653b3, bVar);
    }

    public static androidx.lifecycle.I c(C1653b3 c1653b3, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1653b3.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
