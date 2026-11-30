package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w0 implements dl0.e<g> {
    private final m module;
    private final dl0.j<f2> photoPassDetailEntityConfigProvider;

    private w0(m mVar, dl0.j<f2> jVar) {
        this.module = mVar;
        this.photoPassDetailEntityConfigProvider = jVar;
    }

    public static w0 a(m mVar, dl0.j<f2> jVar) {
        return new w0(mVar, jVar);
    }

    public static g c(m mVar, f2 f2Var) {
        return (g) dl0.i.e(mVar.J(f2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (f2) this.photoPassDetailEntityConfigProvider.get());
    }
}
