package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoModule_ProvideEntryRequestActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1669d1 implements p015f7.d<x8.M> {
    private final C1660c1 a;
    private final p042o7.b<p8.q> b;

    public C1669d1(C1660c1 c1660c1, p042o7.b<p8.q> bVar) {
        this.a = c1660c1;
        this.b = bVar;
    }

    public static C1669d1 a(C1660c1 c1660c1, p042o7.b<p8.q> bVar) {
        return new C1669d1(c1660c1, bVar);
    }

    public static x8.M c(C1660c1 c1660c1, p8.q qVar) {
        return (x8.M) p015f7.g.e(c1660c1.a(qVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.M get() {
        return c(this.a, this.b.get());
    }
}
