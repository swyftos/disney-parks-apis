package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdModule_ProvideJoinGroupIdActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1795r2 implements p015f7.d<x8.I0> {
    private final C1787q2 a;
    private final p042o7.b<S7.b> b;

    public C1795r2(C1787q2 c1787q2, p042o7.b<S7.b> bVar) {
        this.a = c1787q2;
        this.b = bVar;
    }

    public static C1795r2 a(C1787q2 c1787q2, p042o7.b<S7.b> bVar) {
        return new C1795r2(c1787q2, bVar);
    }

    public static x8.I0 c(C1787q2 c1787q2, S7.b bVar) {
        return (x8.I0) p015f7.g.e(c1787q2.a(bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.I0 get() {
        return c(this.a, this.b.get());
    }
}
