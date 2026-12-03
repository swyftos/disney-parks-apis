package p070x8;

import T7.f;
import c8.e;
import f7.d;
import o7.b;

/* JADX INFO: compiled from: MobileOrderConflictScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class O1 implements d<N1> {
    private final b<e> a;
    private final b<f> b;

    public O1(b<e> bVar, b<f> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static O1 a(b<e> bVar, b<f> bVar2) {
        return new O1(bVar, bVar2);
    }

    public static N1 c(e eVar, f fVar) {
        return new N1(eVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public N1 get() {
        return c((e) this.a.get(), (f) this.b.get());
    }
}
