package p070x8;

import f7.d;
import o7.b;
import p8.q;

/* JADX INFO: compiled from: FunderfulQRScanScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class F0 implements d<E0> {
    private final b<q> a;

    public F0(b<q> bVar) {
        this.a = bVar;
    }

    public static F0 a(b<q> bVar) {
        return new F0(bVar);
    }

    public static E0 c(q qVar) {
        return new E0(qVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public E0 get() {
        return c((q) this.a.get());
    }
}
