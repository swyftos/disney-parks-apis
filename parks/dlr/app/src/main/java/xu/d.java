package xu;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class d implements tk0.e<gv.a> {
    private final a module;

    private d(a aVar) {
        this.module = aVar;
    }

    public static d a(a aVar) {
        return new d(aVar);
    }

    public static gv.a c(a aVar) {
        return (gv.a) i.e(aVar.getScreenHeader());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gv.a get() {
        return c(this.module);
    }
}
