package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.f2> modelProvider;
    private final d module;

    private t(d dVar, dl0.j<iu.f2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static t a(d dVar, dl0.j<iu.f2> jVar) {
        return new t(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.f2 f2Var) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.q(f2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.f2) this.modelProvider.get());
    }
}
