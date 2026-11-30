package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j4 implements dl0.e<ln0.w> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c2 module;

    private j4(c2 c2Var, dl0.j<ln0.m> jVar) {
        this.module = c2Var;
        this.dbManagerProvider = jVar;
    }

    public static j4 a(c2 c2Var, dl0.j<ln0.m> jVar) {
        return new j4(c2Var, jVar);
    }

    public static ln0.w c(c2 c2Var, ln0.m mVar) {
        return (ln0.w) dl0.i.e(c2Var.g0(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln0.w get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
