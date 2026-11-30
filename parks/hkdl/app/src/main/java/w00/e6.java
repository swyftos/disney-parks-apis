package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e6 implements dl0.e<m10.q0> {
    private final c6 module;
    private final dl0.j<ep.q> parkLibLocalizationUtilsProvider;

    private e6(c6 c6Var, dl0.j<ep.q> jVar) {
        this.module = c6Var;
        this.parkLibLocalizationUtilsProvider = jVar;
    }

    public static e6 a(c6 c6Var, dl0.j<ep.q> jVar) {
        return new e6(c6Var, jVar);
    }

    public static m10.q0 c(c6 c6Var, ep.q qVar) {
        return (m10.q0) dl0.i.e(c6Var.b(qVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m10.q0 get() {
        return c(this.module, (ep.q) this.parkLibLocalizationUtilsProvider.get());
    }
}
