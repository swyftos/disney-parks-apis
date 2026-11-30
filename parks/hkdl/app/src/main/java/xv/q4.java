package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q4 implements dl0.e<r60.a> {
    private final dl0.j<hw.c> managerProvider;
    private final c2 module;

    private q4(c2 c2Var, dl0.j<hw.c> jVar) {
        this.module = c2Var;
        this.managerProvider = jVar;
    }

    public static q4 a(c2 c2Var, dl0.j<hw.c> jVar) {
        return new q4(c2Var, jVar);
    }

    public static r60.a c(c2 c2Var, hw.c cVar) {
        return (r60.a) dl0.i.e(c2Var.n0(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r60.a get() {
        return c(this.module, (hw.c) this.managerProvider.get());
    }
}
