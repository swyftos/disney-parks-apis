package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o3 implements dl0.e<js.e0> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private o3(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static o3 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new o3(k1Var, jVar);
    }

    public static js.e0 c(k1 k1Var, ep.w wVar) {
        return (js.e0) dl0.i.e(k1Var.C0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.e0 get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
