package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d0 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.p2> modelProvider;
    private final d module;

    private d0(d dVar, dl0.j<iu.p2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static d0 a(d dVar, dl0.j<iu.p2> jVar) {
        return new d0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.p2 p2Var) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.A(p2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.p2) this.modelProvider.get());
    }
}
