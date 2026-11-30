package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c4 implements dl0.e<dt.b> {
    private final dl0.j<j10.c> dynamicCTAProvider;
    private final c2 module;

    private c4(c2 c2Var, dl0.j<j10.c> jVar) {
        this.module = c2Var;
        this.dynamicCTAProvider = jVar;
    }

    public static c4 a(c2 c2Var, dl0.j<j10.c> jVar) {
        return new c4(c2Var, jVar);
    }

    public static dt.b c(c2 c2Var, j10.c cVar) {
        return (dt.b) dl0.i.e(c2Var.Z(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dt.b get() {
        return c(this.module, (j10.c) this.dynamicCTAProvider.get());
    }
}
