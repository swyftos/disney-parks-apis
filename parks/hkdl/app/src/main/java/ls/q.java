package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.g1> modelProvider;
    private final d module;

    private q(d dVar, dl0.j<iu.g1> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static q a(d dVar, dl0.j<iu.g1> jVar) {
        return new q(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.g1 g1Var) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.n(g1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.g1) this.modelProvider.get());
    }
}
