package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l2 implements dl0.e<js.m> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private l2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static l2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new l2(k1Var, jVar);
    }

    public static js.m c(k1 k1Var, ep.w wVar) {
        return (js.m) dl0.i.e(k1Var.Z(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.m get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
