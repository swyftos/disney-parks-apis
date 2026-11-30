package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c1 implements dl0.e<ov.a> {
    private final x0 module;

    private c1(x0 x0Var) {
        this.module = x0Var;
    }

    public static c1 a(x0 x0Var) {
        return new c1(x0Var);
    }

    public static ov.a c(x0 x0Var) {
        return (ov.a) dl0.i.e(x0Var.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ov.a get() {
        return c(this.module);
    }
}
