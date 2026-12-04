package p070x8;

import R7.e;
import U7.l;
import f7.d;
import o7.b;
import p8.q;

/* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class L implements d<H> {
    private final b<l> a;
    private final b<e> b;
    private final b<q> c;
    private final b<u8.b> d;

    public L(b<l> bVar, b<e> bVar2, b<q> bVar3, b<u8.b> bVar4) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
    }

    public static L a(b<l> bVar, b<e> bVar2, b<q> bVar3, b<u8.b> bVar4) {
        return new L(bVar, bVar2, bVar3, bVar4);
    }

    public static H c(l lVar, e eVar, q qVar, u8.b bVar) {
        return new H(lVar, eVar, qVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public H get() {
        return c((l) this.a.get(), (e) this.b.get(), (q) this.c.get(), (u8.b) this.d.get());
    }
}
