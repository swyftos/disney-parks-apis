package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t2 implements dl0.e<js.y> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private t2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static t2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new t2(k1Var, jVar);
    }

    public static js.y c(k1 k1Var, ep.w wVar) {
        return (js.y) dl0.i.e(k1Var.h0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.y get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
