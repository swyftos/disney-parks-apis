package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v0 implements dl0.e<g> {
    private final m module;
    private final dl0.j<d2> photoPassDetailConfigProvider;

    private v0(m mVar, dl0.j<d2> jVar) {
        this.module = mVar;
        this.photoPassDetailConfigProvider = jVar;
    }

    public static v0 a(m mVar, dl0.j<d2> jVar) {
        return new v0(mVar, jVar);
    }

    public static g c(m mVar, d2 d2Var) {
        return (g) dl0.i.e(mVar.I(d2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (d2) this.photoPassDetailConfigProvider.get());
    }
}
