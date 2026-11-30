package xv;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x implements dl0.e<List<v10.u>> {
    private final w module;

    private x(w wVar) {
        this.module = wVar;
    }

    public static x a(w wVar) {
        return new x(wVar);
    }

    public static List<v10.u> c(w wVar) {
        return (List) dl0.i.e(wVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<v10.u> get() {
        return c(this.module);
    }
}
