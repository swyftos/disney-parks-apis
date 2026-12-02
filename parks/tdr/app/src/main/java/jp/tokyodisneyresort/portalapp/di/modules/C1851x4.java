package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ParkInfoScreenModule_ProvideParkInfoScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1851x4 implements p015f7.d<androidx.lifecycle.I> {
    private final C1824u4 a;
    private final p042o7.b<w8.d> b;

    public C1851x4(C1824u4 c1824u4, p042o7.b<w8.d> bVar) {
        this.a = c1824u4;
        this.b = bVar;
    }

    public static C1851x4 a(C1824u4 c1824u4, p042o7.b<w8.d> bVar) {
        return new C1851x4(c1824u4, bVar);
    }

    public static androidx.lifecycle.I c(C1824u4 c1824u4, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1824u4.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
