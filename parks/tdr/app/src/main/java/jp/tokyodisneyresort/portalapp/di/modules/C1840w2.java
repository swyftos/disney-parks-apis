package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule_ProvideListModeActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1840w2 implements p015f7.d<x8.R0> {
    private final C1822u2 a;
    private final p042o7.b<T7.f> b;

    public C1840w2(C1822u2 c1822u2, p042o7.b<T7.f> bVar) {
        this.a = c1822u2;
        this.b = bVar;
    }

    public static C1840w2 a(C1822u2 c1822u2, p042o7.b<T7.f> bVar) {
        return new C1840w2(c1822u2, bVar);
    }

    public static x8.R0 c(C1822u2 c1822u2, T7.f fVar) {
        return (x8.R0) p015f7.g.e(c1822u2.b(fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.R0 get() {
        return c(this.a, this.b.get());
    }
}
