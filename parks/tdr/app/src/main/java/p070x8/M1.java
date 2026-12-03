package p070x8;

import f7.d;
import o7.b;
import t8.f;

/* JADX INFO: compiled from: MessageListScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class M1 implements d<L1> {
    private final b<d8.b> a;
    private final b<f> b;

    public M1(b<d8.b> bVar, b<f> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static M1 a(b<d8.b> bVar, b<f> bVar2) {
        return new M1(bVar, bVar2);
    }

    public static L1 c(d8.b bVar, f fVar) {
        return new L1(bVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public L1 get() {
        return c((d8.b) this.a.get(), (f) this.b.get());
    }
}
