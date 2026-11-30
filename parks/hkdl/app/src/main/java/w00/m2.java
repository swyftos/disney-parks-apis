package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m2 implements dl0.e<js.n> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private m2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static m2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new m2(k1Var, jVar);
    }

    public static js.n c(k1 k1Var, ep.w wVar) {
        return (js.n) dl0.i.e(k1Var.a0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.n get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
