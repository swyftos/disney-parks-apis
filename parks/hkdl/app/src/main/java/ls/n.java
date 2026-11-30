package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.d0> modelProvider;
    private final d module;

    private n(d dVar, dl0.j<iu.d0> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static n a(d dVar, dl0.j<iu.d0> jVar) {
        return new n(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.d0 d0Var) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.k(d0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.d0) this.modelProvider.get());
    }
}
