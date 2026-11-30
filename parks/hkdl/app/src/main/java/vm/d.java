package vm;

import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<tm.a> {
    private final c module;

    private d(c cVar) {
        this.module = cVar;
    }

    public static d a(c cVar) {
        return new d(cVar);
    }

    public static tm.a c(c cVar) {
        return (tm.a) i.e(cVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tm.a get() {
        return c(this.module);
    }
}
