package p070x8;

import R7.e;
import f7.d;
import o7.b;

/* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class O implements d<N> {
    private final b<e> a;

    public O(b<e> bVar) {
        this.a = bVar;
    }

    public static O a(b<e> bVar) {
        return new O(bVar);
    }

    public static N c(e eVar) {
        return new N(eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public N get() {
        return c((e) this.a.get());
    }
}
