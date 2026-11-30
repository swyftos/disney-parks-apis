package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f1 implements dl0.e<g> {
    private final m module;
    private final dl0.j<l2> spaDetailConfigProvider;

    private f1(m mVar, dl0.j<l2> jVar) {
        this.module = mVar;
        this.spaDetailConfigProvider = jVar;
    }

    public static f1 a(m mVar, dl0.j<l2> jVar) {
        return new f1(mVar, jVar);
    }

    public static g c(m mVar, l2 l2Var) {
        return (g) dl0.i.e(mVar.S(l2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (l2) this.spaDetailConfigProvider.get());
    }
}
