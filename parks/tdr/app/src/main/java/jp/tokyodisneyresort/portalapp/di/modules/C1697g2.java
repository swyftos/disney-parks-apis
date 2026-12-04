package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule_ProvideFutureMultiAssignScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1697g2 implements p015f7.d<x8.G0> {
    private final C1688f2 a;
    private final p042o7.b<W7.b> b;

    public C1697g2(C1688f2 c1688f2, p042o7.b<W7.b> bVar) {
        this.a = c1688f2;
        this.b = bVar;
    }

    public static C1697g2 a(C1688f2 c1688f2, p042o7.b<W7.b> bVar) {
        return new C1697g2(c1688f2, bVar);
    }

    public static x8.G0 c(C1688f2 c1688f2, W7.b bVar) {
        return (x8.G0) p015f7.g.e(c1688f2.a(bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.G0 get() {
        return c(this.a, this.b.get());
    }
}
