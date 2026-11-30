package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m1 implements dl0.e<js.a> {
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private m1(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<qm.n> jVar2) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static m1 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<qm.n> jVar2) {
        return new m1(k1Var, jVar, jVar2);
    }

    public static js.a c(k1 k1Var, ep.w wVar, qm.n nVar) {
        return (js.a) dl0.i.e(k1Var.A(wVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.a get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
