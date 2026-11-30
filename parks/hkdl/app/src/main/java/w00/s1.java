package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class s1 implements dl0.e<hp.t> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private s1(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static s1 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new s1(k1Var, jVar);
    }

    public static hp.t c(k1 k1Var, ep.w wVar) {
        return (hp.t) dl0.i.e(k1Var.G(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hp.t get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
