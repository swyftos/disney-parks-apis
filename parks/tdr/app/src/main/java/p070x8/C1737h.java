package p070x8;

import T7.f;
import f7.d;
import o7.b;
import s8.a;

/* JADX INFO: renamed from: x8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1737h implements d<C1732g> {
    private final b<d8.b> a;
    private final b<f> b;
    private final b<a> c;

    public C1737h(b<d8.b> bVar, b<f> bVar2, b<a> bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
    }

    public static C1737h a(b<d8.b> bVar, b<f> bVar2, b<a> bVar3) {
        return new C1737h(bVar, bVar2, bVar3);
    }

    public static C1732g c(d8.b bVar, f fVar, a aVar) {
        return new C1732g(bVar, fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1732g get() {
        return c((d8.b) this.a.get(), (f) this.b.get(), (a) this.c.get());
    }
}
