package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule_ProvideWinningEntryRequestDetailActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W7 implements p015f7.d<x8.r4> {
    private final V7 a;
    private final p042o7.b<p8.q> b;

    public W7(V7 v9, p042o7.b<p8.q> bVar) {
        this.a = v9;
        this.b = bVar;
    }

    public static W7 a(V7 v9, p042o7.b<p8.q> bVar) {
        return new W7(v9, bVar);
    }

    public static x8.r4 c(V7 v9, p8.q qVar) {
        return (x8.r4) p015f7.g.e(v9.a(qVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.r4 get() {
        return c(this.a, this.b.get());
    }
}
