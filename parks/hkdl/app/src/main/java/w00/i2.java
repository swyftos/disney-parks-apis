package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i2 implements dl0.e<js.i> {
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private i2(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<qm.n> jVar2) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static i2 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<qm.n> jVar2) {
        return new i2(k1Var, jVar, jVar2);
    }

    public static js.i c(k1 k1Var, ep.w wVar, qm.n nVar) {
        return (js.i) dl0.i.e(k1Var.W(wVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.i get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
