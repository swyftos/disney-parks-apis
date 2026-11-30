package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class u1 implements dl0.e<js.l> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private u1(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static u1 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new u1(k1Var, jVar);
    }

    public static js.l c(k1 k1Var, ep.w wVar) {
        return (js.l) dl0.i.e(k1Var.I(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.l get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
