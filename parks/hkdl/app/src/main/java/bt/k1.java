package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k1 implements dl0.e<g> {
    private final m module;
    private final dl0.j<n2> tourDetailConfigProvider;

    private k1(m mVar, dl0.j<n2> jVar) {
        this.module = mVar;
        this.tourDetailConfigProvider = jVar;
    }

    public static k1 a(m mVar, dl0.j<n2> jVar) {
        return new k1(mVar, jVar);
    }

    public static g c(m mVar, n2 n2Var) {
        return (g) dl0.i.e(mVar.X(n2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (n2) this.tourDetailConfigProvider.get());
    }
}
