package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class q2 implements dl0.e<js.q> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private q2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static q2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new q2(k1Var, jVar);
    }

    public static js.q c(k1 k1Var, ep.w wVar) {
        return (js.q) dl0.i.e(k1Var.e0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.q get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
