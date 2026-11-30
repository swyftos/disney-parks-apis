package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x3 implements dl0.e<wt.m> {
    private final c2 module;

    private x3(c2 c2Var) {
        this.module = c2Var;
    }

    public static x3 a(c2 c2Var) {
        return new x3(c2Var);
    }

    public static wt.m c(c2 c2Var) {
        return (wt.m) dl0.i.e(c2Var.U());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wt.m get() {
        return c(this.module);
    }
}
