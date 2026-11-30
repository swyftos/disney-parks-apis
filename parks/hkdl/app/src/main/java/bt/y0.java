package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y0 implements dl0.e<g> {
    private final m module;
    private final dl0.j<h2> recreationDetailConfigProvider;

    private y0(m mVar, dl0.j<h2> jVar) {
        this.module = mVar;
        this.recreationDetailConfigProvider = jVar;
    }

    public static y0 a(m mVar, dl0.j<h2> jVar) {
        return new y0(mVar, jVar);
    }

    public static g c(m mVar, h2 h2Var) {
        return (g) dl0.i.e(mVar.L(h2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (h2) this.recreationDetailConfigProvider.get());
    }
}
