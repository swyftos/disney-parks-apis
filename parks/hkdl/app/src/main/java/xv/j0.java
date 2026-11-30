package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j0 implements dl0.e<a30.d> {
    private final dl0.j<jw.f> hkdlEnvironmentProvider;
    private final dl0.j<pv.e0> hkdlStartUpEntitiesProvider;
    private final h0 module;

    private j0(h0 h0Var, dl0.j<jw.f> jVar, dl0.j<pv.e0> jVar2) {
        this.module = h0Var;
        this.hkdlEnvironmentProvider = jVar;
        this.hkdlStartUpEntitiesProvider = jVar2;
    }

    public static j0 a(h0 h0Var, dl0.j<jw.f> jVar, dl0.j<pv.e0> jVar2) {
        return new j0(h0Var, jVar, jVar2);
    }

    public static a30.d c(h0 h0Var, jw.f fVar, pv.e0 e0Var) {
        return (a30.d) dl0.i.e(h0Var.b(fVar, e0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a30.d get() {
        return c(this.module, (jw.f) this.hkdlEnvironmentProvider.get(), (pv.e0) this.hkdlStartUpEntitiesProvider.get());
    }
}
