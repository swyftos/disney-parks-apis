package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t1 implements dl0.e<hp.k0> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private t1(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static t1 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new t1(k1Var, jVar);
    }

    public static hp.k0 c(k1 k1Var, ep.w wVar) {
        return (hp.k0) dl0.i.e(k1Var.H(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hp.k0 get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
