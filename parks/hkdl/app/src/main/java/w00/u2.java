package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class u2 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private u2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static u2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new u2(k1Var, jVar);
    }

    public static androidx.lifecycle.r1 c(k1 k1Var, ep.w wVar) {
        return (androidx.lifecycle.r1) dl0.i.e(k1Var.i0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
