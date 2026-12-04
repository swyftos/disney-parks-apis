package p081z7;

import J7.c;
import T7.f;
import U7.l;
import e8.n;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import n8.e;
import p015f7.d;
import p015f7.g;
import p042o7.b;
import p069w7.U;
import p8.q;
import x8.G1;

/* JADX INFO: compiled from: MainScreenModule_ProvideMainScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class h implements d<G1> {
    private final e a;
    private final b<s8.d> b;
    private final b<e> c;
    private final b<n> d;
    private final b<q> e;
    private final b<U> f;
    private final b<l> g;
    private final b<OnlinePhotoLogic> h;
    private final b<o8.b> i;
    private final b<f> j;
    private final b<b8.f> k;
    private final b<c> l;
    private final b<K7.b> m;
    private final b<t8.f> n;

    public h(e eVar, b<s8.d> bVar, b<e> bVar2, b<n> bVar3, b<q> bVar4, b<U> bVar5, b<l> bVar6, b<OnlinePhotoLogic> bVar7, b<o8.b> bVar8, b<f> bVar9, b<b8.f> bVar10, b<c> bVar11, b<K7.b> bVar12, b<t8.f> bVar13) {
        this.a = eVar;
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
    }

    public static h a(e eVar, b<s8.d> bVar, b<e> bVar2, b<n> bVar3, b<q> bVar4, b<U> bVar5, b<l> bVar6, b<OnlinePhotoLogic> bVar7, b<o8.b> bVar8, b<f> bVar9, b<b8.f> bVar10, b<c> bVar11, b<K7.b> bVar12, b<t8.f> bVar13) {
        return new h(eVar, bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13);
    }

    public static G1 c(e eVar, s8.d dVar, e eVar2, n nVar, q qVar, U u, l lVar, OnlinePhotoLogic onlinePhotoLogic, o8.b bVar, f fVar, b8.f fVar2, c cVar, K7.b bVar2, t8.f fVar3) {
        return (G1) g.e(eVar.a(dVar, eVar2, nVar, qVar, u, lVar, onlinePhotoLogic, bVar, fVar, fVar2, cVar, bVar2, fVar3));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public G1 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get(), this.j.get(), this.k.get(), this.l.get(), this.m.get(), this.n.get());
    }
}
