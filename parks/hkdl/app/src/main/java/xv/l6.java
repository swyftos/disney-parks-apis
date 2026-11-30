package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l6 implements dl0.e<y20.t> {
    private final dl0.j<jw.f> hkdlEnvironmentProvider;
    private final a6 module;

    private l6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.hkdlEnvironmentProvider = jVar;
    }

    public static l6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new l6(a6Var, jVar);
    }

    public static y20.t c(a6 a6Var, jw.f fVar) {
        return (y20.t) dl0.i.e(a6Var.k(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.t get() {
        return c(this.module, (jw.f) this.hkdlEnvironmentProvider.get());
    }
}
