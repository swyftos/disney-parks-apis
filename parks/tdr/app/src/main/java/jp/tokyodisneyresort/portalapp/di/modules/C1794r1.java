package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenModule_ProvideEntryRequestActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1794r1 implements p015f7.d<x8.P> {
    private final C1714i1 a;
    private final p042o7.b<R7.e> b;
    private final p042o7.b<p8.q> c;
    private final p042o7.b<T7.f> d;
    private final p042o7.b<c8.e> e;

    public C1794r1(C1714i1 c1714i1, p042o7.b<R7.e> bVar, p042o7.b<p8.q> bVar2, p042o7.b<T7.f> bVar3, p042o7.b<c8.e> bVar4) {
        this.a = c1714i1;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
    }

    public static C1794r1 a(C1714i1 c1714i1, p042o7.b<R7.e> bVar, p042o7.b<p8.q> bVar2, p042o7.b<T7.f> bVar3, p042o7.b<c8.e> bVar4) {
        return new C1794r1(c1714i1, bVar, bVar2, bVar3, bVar4);
    }

    public static x8.P c(C1714i1 c1714i1, R7.e eVar, p8.q qVar, T7.f fVar, c8.e eVar2) {
        return (x8.P) p015f7.g.e(c1714i1.a(eVar, qVar, fVar, eVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.P get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
