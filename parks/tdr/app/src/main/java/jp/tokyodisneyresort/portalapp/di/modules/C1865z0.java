package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideUserActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1865z0 implements p015f7.d<x8.o4> {
    private final p042o7.b<Z7.e> a;
    private final p042o7.b<t8.f> b;
    private final p042o7.b<n8.e> c;
    private final p042o7.b<R7.e> d;
    private final p042o7.b<p8.q> e;
    private final p042o7.b<V7.a> f;
    private final p042o7.b<U7.l> g;
    private final p042o7.b<h8.k> h;
    private final p042o7.b<T7.f> i;
    private final p042o7.b<OnlinePhotoLogic> j;
    private final p042o7.b<e8.n> k;
    private final p042o7.b<q8.a> l;
    private final p042o7.b<S7.b> m;
    private final p042o7.b<b8.f> n;
    private final p042o7.b<j8.c> o;
    private final p042o7.b<p069w7.U> p;
    private final p042o7.b<Context> q;

    public C1865z0(p042o7.b<Z7.e> bVar, p042o7.b<t8.f> bVar2, p042o7.b<n8.e> bVar3, p042o7.b<R7.e> bVar4, p042o7.b<p8.q> bVar5, p042o7.b<V7.a> bVar6, p042o7.b<U7.l> bVar7, p042o7.b<h8.k> bVar8, p042o7.b<T7.f> bVar9, p042o7.b<OnlinePhotoLogic> bVar10, p042o7.b<e8.n> bVar11, p042o7.b<q8.a> bVar12, p042o7.b<S7.b> bVar13, p042o7.b<b8.f> bVar14, p042o7.b<j8.c> bVar15, p042o7.b<p069w7.U> bVar16, p042o7.b<Context> bVar17) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = bVar5;
        this.f = bVar6;
        this.g = bVar7;
        this.h = bVar8;
        this.i = bVar9;
        this.j = bVar10;
        this.k = bVar11;
        this.l = bVar12;
        this.m = bVar13;
        this.n = bVar14;
        this.o = bVar15;
        this.p = bVar16;
        this.q = bVar17;
    }

    public static C1865z0 a(p042o7.b<Z7.e> bVar, p042o7.b<t8.f> bVar2, p042o7.b<n8.e> bVar3, p042o7.b<R7.e> bVar4, p042o7.b<p8.q> bVar5, p042o7.b<V7.a> bVar6, p042o7.b<U7.l> bVar7, p042o7.b<h8.k> bVar8, p042o7.b<T7.f> bVar9, p042o7.b<OnlinePhotoLogic> bVar10, p042o7.b<e8.n> bVar11, p042o7.b<q8.a> bVar12, p042o7.b<S7.b> bVar13, p042o7.b<b8.f> bVar14, p042o7.b<j8.c> bVar15, p042o7.b<p069w7.U> bVar16, p042o7.b<Context> bVar17) {
        return new C1865z0(bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17);
    }

    public static x8.o4 c(Z7.e eVar, t8.f fVar, n8.e eVar2, R7.e eVar3, p8.q qVar, V7.a aVar, U7.l lVar, h8.k kVar, T7.f fVar2, OnlinePhotoLogic onlinePhotoLogic, e8.n nVar, q8.a aVar2, S7.b bVar, b8.f fVar3, j8.c cVar, p069w7.U u, Context context) {
        return (x8.o4) p015f7.g.e(C1677e0.INSTANCE.u(eVar, fVar, eVar2, eVar3, qVar, aVar, lVar, kVar, fVar2, onlinePhotoLogic, nVar, aVar2, bVar, fVar3, cVar, u, context));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.o4 get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get(), this.j.get(), this.k.get(), this.l.get(), this.m.get(), this.n.get(), this.o.get(), this.p.get(), this.q.get());
    }
}
