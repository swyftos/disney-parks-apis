package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvidePriorityPassActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K5 implements p015f7.d<x8.q3> {
    private final C5 a;
    private final p042o7.b<U7.l> b;
    private final p042o7.b<p8.q> c;
    private final p042o7.b<h8.k> d;
    private final p042o7.b<T7.f> e;
    private final p042o7.b<q8.a> f;
    private final p042o7.b<i8.h> g;
    private final p042o7.b<b8.f> h;
    private final p042o7.b<c8.e> i;

    public K5(C5 c9, p042o7.b<U7.l> bVar, p042o7.b<p8.q> bVar2, p042o7.b<h8.k> bVar3, p042o7.b<T7.f> bVar4, p042o7.b<q8.a> bVar5, p042o7.b<i8.h> bVar6, p042o7.b<b8.f> bVar7, p042o7.b<c8.e> bVar8) {
        this.a = c9;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
        this.f = bVar5;
        this.g = bVar6;
        this.h = bVar7;
        this.i = bVar8;
    }

    public static K5 a(C5 c9, p042o7.b<U7.l> bVar, p042o7.b<p8.q> bVar2, p042o7.b<h8.k> bVar3, p042o7.b<T7.f> bVar4, p042o7.b<q8.a> bVar5, p042o7.b<i8.h> bVar6, p042o7.b<b8.f> bVar7, p042o7.b<c8.e> bVar8) {
        return new K5(c9, bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8);
    }

    public static x8.q3 c(C5 c9, U7.l lVar, p8.q qVar, h8.k kVar, T7.f fVar, q8.a aVar, i8.h hVar, b8.f fVar2, c8.e eVar) {
        return (x8.q3) p015f7.g.e(c9.c(lVar, qVar, kVar, fVar, aVar, hVar, fVar2, eVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.q3 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get());
    }
}
