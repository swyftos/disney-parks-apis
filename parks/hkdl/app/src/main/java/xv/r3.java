package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r3 implements dl0.e<n60.f> {
    private final c2 module;

    private r3(c2 c2Var) {
        this.module = c2Var;
    }

    public static r3 a(c2 c2Var) {
        return new r3(c2Var);
    }

    public static n60.f c(c2 c2Var) {
        return (n60.f) dl0.i.e(c2Var.O());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n60.f get() {
        return c(this.module);
    }
}
