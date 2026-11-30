package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z1 implements dl0.e<ln0.w> {
    private final dl0.j<ln0.w> finderDBProvider;
    private final x1 module;

    private z1(x1 x1Var, dl0.j<ln0.w> jVar) {
        this.module = x1Var;
        this.finderDBProvider = jVar;
    }

    public static z1 a(x1 x1Var, dl0.j<ln0.w> jVar) {
        return new z1(x1Var, jVar);
    }

    public static ln0.w c(x1 x1Var, ln0.w wVar) {
        return (ln0.w) dl0.i.e(x1Var.b(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln0.w get() {
        return c(this.module, (ln0.w) this.finderDBProvider.get());
    }
}
