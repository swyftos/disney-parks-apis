package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y0 implements dl0.e<ln0.i> {
    private final x0 module;

    private y0(x0 x0Var) {
        this.module = x0Var;
    }

    public static y0 a(x0 x0Var) {
        return new y0(x0Var);
    }

    public static ln0.i c(x0 x0Var) {
        return (ln0.i) dl0.i.e(x0Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln0.i get() {
        return c(this.module);
    }
}
