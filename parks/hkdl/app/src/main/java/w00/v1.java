package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class v1 implements dl0.e<js.d> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private v1(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static v1 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new v1(k1Var, jVar);
    }

    public static js.d c(k1 k1Var, ep.w wVar) {
        return (js.d) dl0.i.e(k1Var.J(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.d get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
