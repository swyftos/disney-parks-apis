package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class j2 implements dl0.e<js.j> {
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private j2(k1 k1Var, dl0.j<ep.w> jVar) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
    }

    public static j2 a(k1 k1Var, dl0.j<ep.w> jVar) {
        return new j2(k1Var, jVar);
    }

    public static js.j c(k1 k1Var, ep.w wVar) {
        return (js.j) dl0.i.e(k1Var.X(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.j get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
