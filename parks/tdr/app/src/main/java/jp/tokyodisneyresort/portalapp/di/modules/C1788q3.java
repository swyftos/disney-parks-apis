package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule_ProvideMyTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1788q3 implements p015f7.d<x8.N2> {
    private final C1770o3 a;
    private final p042o7.b<p8.q> b;
    private final p042o7.b<n8.e> c;
    private final p042o7.b<U7.l> d;
    private final p042o7.b<h8.k> e;
    private final p042o7.b<T7.f> f;
    private final p042o7.b<OnlinePhotoLogic> g;
    private final p042o7.b<e8.n> h;
    private final p042o7.b<c8.e> i;
    private final p042o7.b<q8.a> j;
    private final p042o7.b<S7.b> k;
    private final p042o7.b<o8.b> l;
    private final p042o7.b<t8.f> m;
    private final p042o7.b<OnlinePhotoLogic> n;
    private final p042o7.b<f8.j> o;
    private final p042o7.b<b8.f> p;
    private final p042o7.b<j8.c> q;
    private final p042o7.b<M7.b> r;
    private final p042o7.b<p069w7.U> s;

    public C1788q3(C1770o3 c1770o3, p042o7.b<p8.q> bVar, p042o7.b<n8.e> bVar2, p042o7.b<U7.l> bVar3, p042o7.b<h8.k> bVar4, p042o7.b<T7.f> bVar5, p042o7.b<OnlinePhotoLogic> bVar6, p042o7.b<e8.n> bVar7, p042o7.b<c8.e> bVar8, p042o7.b<q8.a> bVar9, p042o7.b<S7.b> bVar10, p042o7.b<o8.b> bVar11, p042o7.b<t8.f> bVar12, p042o7.b<OnlinePhotoLogic> bVar13, p042o7.b<f8.j> bVar14, p042o7.b<b8.f> bVar15, p042o7.b<j8.c> bVar16, p042o7.b<M7.b> bVar17, p042o7.b<p069w7.U> bVar18) {
        this.a = c1770o3;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
        this.f = bVar5;
        this.g = bVar6;
        this.h = bVar7;
        this.i = bVar8;
        this.j = bVar9;
        this.k = bVar10;
        this.l = bVar11;
        this.m = bVar12;
        this.n = bVar13;
        this.o = bVar14;
        this.p = bVar15;
        this.q = bVar16;
        this.r = bVar17;
        this.s = bVar18;
    }

    public static C1788q3 a(C1770o3 c1770o3, p042o7.b<p8.q> bVar, p042o7.b<n8.e> bVar2, p042o7.b<U7.l> bVar3, p042o7.b<h8.k> bVar4, p042o7.b<T7.f> bVar5, p042o7.b<OnlinePhotoLogic> bVar6, p042o7.b<e8.n> bVar7, p042o7.b<c8.e> bVar8, p042o7.b<q8.a> bVar9, p042o7.b<S7.b> bVar10, p042o7.b<o8.b> bVar11, p042o7.b<t8.f> bVar12, p042o7.b<OnlinePhotoLogic> bVar13, p042o7.b<f8.j> bVar14, p042o7.b<b8.f> bVar15, p042o7.b<j8.c> bVar16, p042o7.b<M7.b> bVar17, p042o7.b<p069w7.U> bVar18) {
        return new C1788q3(c1770o3, bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18);
    }

    public static x8.N2 c(C1770o3 c1770o3, p8.q qVar, n8.e eVar, U7.l lVar, h8.k kVar, T7.f fVar, OnlinePhotoLogic onlinePhotoLogic, e8.n nVar, c8.e eVar2, q8.a aVar, S7.b bVar, o8.b bVar2, t8.f fVar2, OnlinePhotoLogic onlinePhotoLogic2, f8.j jVar, b8.f fVar3, j8.c cVar, M7.b bVar3, p069w7.U u) {
        return (x8.N2) p015f7.g.e(c1770o3.b(qVar, eVar, lVar, kVar, fVar, onlinePhotoLogic, nVar, eVar2, aVar, bVar, bVar2, fVar2, onlinePhotoLogic2, jVar, fVar3, cVar, bVar3, u));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.N2 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get(), this.j.get(), this.k.get(), this.l.get(), this.m.get(), this.n.get(), this.o.get(), this.p.get(), this.q.get(), this.r.get(), this.s.get());
    }
}
