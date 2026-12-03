package p070x8;

import T7.f;
import U7.l;
import f7.d;
import h8.k;
import i8.h;
import o7.b;
import p8.q;
import q8.a;

/* JADX INFO: compiled from: MobileOrderTicketSelectScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class R1 implements d<Q1> {
    private final b<l> a;
    private final b<k> b;
    private final b<q> c;
    private final b<f> d;
    private final b<a> e;
    private final b<h> f;
    private final b<b8.f> g;

    public R1(b<l> bVar, b<k> bVar2, b<q> bVar3, b<f> bVar4, b<a> bVar5, b<h> bVar6, b<b8.f> bVar7) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = bVar5;
        this.f = bVar6;
        this.g = bVar7;
    }

    public static R1 a(b<l> bVar, b<k> bVar2, b<q> bVar3, b<f> bVar4, b<a> bVar5, b<h> bVar6, b<b8.f> bVar7) {
        return new R1(bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7);
    }

    public static Q1 c(l lVar, k kVar, q qVar, f fVar, a aVar, h hVar, b8.f fVar2) {
        return new Q1(lVar, kVar, qVar, fVar, aVar, hVar, fVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Q1 get() {
        return c((l) this.a.get(), (k) this.b.get(), (q) this.c.get(), (f) this.d.get(), (a) this.e.get(), (h) this.f.get(), (b8.f) this.g.get());
    }
}
