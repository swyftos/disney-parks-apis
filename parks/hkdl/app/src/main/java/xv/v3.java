package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v3 implements dl0.e<n80.d> {
    private final c2 module;

    private v3(c2 c2Var) {
        this.module = c2Var;
    }

    public static v3 a(c2 c2Var) {
        return new v3(c2Var);
    }

    public static n80.d c(c2 c2Var) {
        return (n80.d) dl0.i.e(c2Var.S());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n80.d get() {
        return c(this.module);
    }
}
