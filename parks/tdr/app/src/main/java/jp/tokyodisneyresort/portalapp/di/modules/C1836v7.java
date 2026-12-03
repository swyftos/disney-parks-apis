package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketDetailScreenModule_ProvideTicketDetailScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1836v7 implements p015f7.d<x8.D3> {
    private final C1818t7 a;
    private final p042o7.b<p8.q> b;
    private final p042o7.b<U7.l> c;

    public C1836v7(C1818t7 c1818t7, p042o7.b<p8.q> bVar, p042o7.b<U7.l> bVar2) {
        this.a = c1818t7;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1836v7 a(C1818t7 c1818t7, p042o7.b<p8.q> bVar, p042o7.b<U7.l> bVar2) {
        return new C1836v7(c1818t7, bVar, bVar2);
    }

    public static x8.D3 c(C1818t7 c1818t7, p8.q qVar, U7.l lVar) {
        return (x8.D3) p015f7.g.e(c1818t7.b(qVar, lVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.D3 get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
