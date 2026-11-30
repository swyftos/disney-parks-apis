package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l1 implements dl0.e<p001t10.a> {
    private final dl0.j<kotlinx.coroutines.l0> coroutineIODispatcherProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private l1(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<qm.n> jVar2, dl0.j<kotlinx.coroutines.l0> jVar3) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.coroutineIODispatcherProvider = jVar3;
    }

    public static l1 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<qm.n> jVar2, dl0.j<kotlinx.coroutines.l0> jVar3) {
        return new l1(k1Var, jVar, jVar2, jVar3);
    }

    public static p001t10.a c(k1 k1Var, ep.w wVar, qm.n nVar, kotlinx.coroutines.l0 l0Var) {
        return (p001t10.a) dl0.i.e(k1Var.z(wVar, nVar, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p001t10.a get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (qm.n) this.crashHelperProvider.get(), (kotlinx.coroutines.l0) this.coroutineIODispatcherProvider.get());
    }
}
