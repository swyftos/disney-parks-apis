package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r2 implements dl0.e<js.r> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private r2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static r2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new r2(k1Var, jVar);
    }

    public static js.r c(k1 k1Var, ep.w wVar) {
        return (js.r) dl0.i.e(k1Var.f0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.r get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
