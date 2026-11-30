package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l2 implements dl0.e<w00.a> {
    private final dl0.j<pv.e0> hkdlStartUpEntitiesProvider;
    private final c2 module;

    private l2(c2 c2Var, dl0.j<pv.e0> jVar) {
        this.module = c2Var;
        this.hkdlStartUpEntitiesProvider = jVar;
    }

    public static l2 a(c2 c2Var, dl0.j<pv.e0> jVar) {
        return new l2(c2Var, jVar);
    }

    public static w00.a c(c2 c2Var, pv.e0 e0Var) {
        return (w00.a) dl0.i.e(c2Var.i(e0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w00.a get() {
        return c(this.module, (pv.e0) this.hkdlStartUpEntitiesProvider.get());
    }
}
