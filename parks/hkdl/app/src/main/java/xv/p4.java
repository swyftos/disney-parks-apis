package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p4 implements dl0.e<dt.b> {
    private final c2 module;

    private p4(c2 c2Var) {
        this.module = c2Var;
    }

    public static p4 a(c2 c2Var) {
        return new p4(c2Var);
    }

    public static dt.b c(c2 c2Var) {
        return (dt.b) dl0.i.e(c2Var.m0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dt.b get() {
        return c(this.module);
    }
}
