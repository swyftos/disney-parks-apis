package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e1 implements dl0.e<ln0.w> {
    private final dl0.j<ln0.w> finderDBProvider;
    private final x0 module;

    private e1(x0 x0Var, dl0.j<ln0.w> jVar) {
        this.module = x0Var;
        this.finderDBProvider = jVar;
    }

    public static e1 a(x0 x0Var, dl0.j<ln0.w> jVar) {
        return new e1(x0Var, jVar);
    }

    public static ln0.w c(x0 x0Var, ln0.w wVar) {
        return (ln0.w) dl0.i.e(x0Var.g(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln0.w get() {
        return c(this.module, (ln0.w) this.finderDBProvider.get());
    }
}
