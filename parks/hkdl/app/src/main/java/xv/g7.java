package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g7 implements dl0.e<js.z> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final e7 module;

    private g7(e7 e7Var, dl0.j<ln0.m> jVar) {
        this.module = e7Var;
        this.dbManagerProvider = jVar;
    }

    public static g7 a(e7 e7Var, dl0.j<ln0.m> jVar) {
        return new g7(e7Var, jVar);
    }

    public static js.z c(e7 e7Var, ln0.m mVar) {
        return (js.z) dl0.i.e(e7Var.b(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.z get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
