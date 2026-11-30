package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k2 implements dl0.e<js.k> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private k2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static k2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new k2(k1Var, jVar);
    }

    public static js.k c(k1 k1Var, ep.w wVar) {
        return (js.k) dl0.i.e(k1Var.Y(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.k get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
