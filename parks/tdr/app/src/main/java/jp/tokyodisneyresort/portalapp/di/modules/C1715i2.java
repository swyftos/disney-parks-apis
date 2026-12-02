package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule_ProvideFutureMultiAssignScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1715i2 implements p015f7.d<androidx.lifecycle.I> {
    private final C1688f2 a;
    private final p042o7.b<w8.d> b;

    public C1715i2(C1688f2 c1688f2, p042o7.b<w8.d> bVar) {
        this.a = c1688f2;
        this.b = bVar;
    }

    public static C1715i2 a(C1688f2 c1688f2, p042o7.b<w8.d> bVar) {
        return new C1715i2(c1688f2, bVar);
    }

    public static androidx.lifecycle.I c(C1688f2 c1688f2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1688f2.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
