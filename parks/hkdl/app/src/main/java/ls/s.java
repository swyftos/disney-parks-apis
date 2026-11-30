package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.c2> modelProvider;
    private final d module;

    private s(d dVar, dl0.j<iu.c2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static s a(d dVar, dl0.j<iu.c2> jVar) {
        return new s(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.c2 c2Var) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.p(c2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.c2) this.modelProvider.get());
    }
}
