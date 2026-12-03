package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketQRScanScreenModule_ProvideTicketQRScanScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1863y7 implements p015f7.d<x8.G3> {
    private final C1854x7 a;
    private final p042o7.b<p8.q> b;
    private final p042o7.b<U7.l> c;
    private final p042o7.b<h8.k> d;
    private final p042o7.b<i8.h> e;

    public C1863y7(C1854x7 c1854x7, p042o7.b<p8.q> bVar, p042o7.b<U7.l> bVar2, p042o7.b<h8.k> bVar3, p042o7.b<i8.h> bVar4) {
        this.a = c1854x7;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
    }

    public static C1863y7 a(C1854x7 c1854x7, p042o7.b<p8.q> bVar, p042o7.b<U7.l> bVar2, p042o7.b<h8.k> bVar3, p042o7.b<i8.h> bVar4) {
        return new C1863y7(c1854x7, bVar, bVar2, bVar3, bVar4);
    }

    public static x8.G3 c(C1854x7 c1854x7, p8.q qVar, U7.l lVar, h8.k kVar, i8.h hVar) {
        return (x8.G3) p015f7.g.e(c1854x7.a(qVar, lVar, kVar, hVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.G3 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
