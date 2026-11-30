package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b4 implements dl0.e<jt.d> {
    private final c2 module;
    private final dl0.j<w00.s> providerProvider;

    private b4(c2 c2Var, dl0.j<w00.s> jVar) {
        this.module = c2Var;
        this.providerProvider = jVar;
    }

    public static b4 a(c2 c2Var, dl0.j<w00.s> jVar) {
        return new b4(c2Var, jVar);
    }

    public static jt.d c(c2 c2Var, w00.s sVar) {
        return (jt.d) dl0.i.e(c2Var.Y(sVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jt.d get() {
        return c(this.module, (w00.s) this.providerProvider.get());
    }
}
