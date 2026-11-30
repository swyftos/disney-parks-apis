package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i3 implements dl0.e<mw.t> {
    private final c2 module;

    private i3(c2 c2Var) {
        this.module = c2Var;
    }

    public static i3 a(c2 c2Var) {
        return new i3(c2Var);
    }

    public static mw.t c(c2 c2Var) {
        return (mw.t) dl0.i.e(c2Var.F());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public mw.t get() {
        return c(this.module);
    }
}
