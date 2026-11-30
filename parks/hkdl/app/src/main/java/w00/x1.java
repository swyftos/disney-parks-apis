package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class x1 implements dl0.e<h10.c> {
    private final dl0.j<h10.d> contentSquareSdkProvider;
    private final k1 module;

    private x1(k1 k1Var, dl0.j<h10.d> jVar) {
        this.module = k1Var;
        this.contentSquareSdkProvider = jVar;
    }

    public static x1 a(k1 k1Var, dl0.j<h10.d> jVar) {
        return new x1(k1Var, jVar);
    }

    public static h10.c c(k1 k1Var, h10.d dVar) {
        return (h10.c) dl0.i.e(k1Var.L(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h10.c get() {
        return c(this.module, (h10.d) this.contentSquareSdkProvider.get());
    }
}
