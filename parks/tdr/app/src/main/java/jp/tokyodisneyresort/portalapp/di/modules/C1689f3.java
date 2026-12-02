package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderModule_ProvideMobileOrderActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1689f3 implements p015f7.d<x8.P1> {
    private final C1680e3 a;
    private final p042o7.b<b8.f> b;
    private final p042o7.b<T7.f> c;
    private final p042o7.b<p8.q> d;
    private final p042o7.b<c8.e> e;
    private final p042o7.b<Z7.e> f;
    private final p042o7.b<t8.f> g;

    public C1689f3(C1680e3 c1680e3, p042o7.b<b8.f> bVar, p042o7.b<T7.f> bVar2, p042o7.b<p8.q> bVar3, p042o7.b<c8.e> bVar4, p042o7.b<Z7.e> bVar5, p042o7.b<t8.f> bVar6) {
        this.a = c1680e3;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
        this.f = bVar5;
        this.g = bVar6;
    }

    public static C1689f3 a(C1680e3 c1680e3, p042o7.b<b8.f> bVar, p042o7.b<T7.f> bVar2, p042o7.b<p8.q> bVar3, p042o7.b<c8.e> bVar4, p042o7.b<Z7.e> bVar5, p042o7.b<t8.f> bVar6) {
        return new C1689f3(c1680e3, bVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }

    public static x8.P1 c(C1680e3 c1680e3, b8.f fVar, T7.f fVar2, p8.q qVar, c8.e eVar, Z7.e eVar2, t8.f fVar3) {
        return (x8.P1) p015f7.g.e(c1680e3.a(fVar, fVar2, qVar, eVar, eVar2, fVar3));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.P1 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }
}
