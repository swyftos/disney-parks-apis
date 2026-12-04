package E8;

import f7.d;

/* JADX INFO: compiled from: StoreFactory_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class c implements d<b> {
    private final o7.b<p066w8.d> a;

    public c(o7.b<p066w8.d> bVar) {
        this.a = bVar;
    }

    public static c a(o7.b<p066w8.d> bVar) {
        return new c(bVar);
    }

    public static b c(p066w8.d dVar) {
        return new b(dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((p066w8.d) this.a.get());
    }
}
