package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class w1 implements dl0.e<h10.h> {
    private final dl0.j<h10.f> contentSquareEnablementPolicyProvider;
    private final k1 module;

    private w1(k1 k1Var, dl0.j<h10.f> jVar) {
        this.module = k1Var;
        this.contentSquareEnablementPolicyProvider = jVar;
    }

    public static w1 a(k1 k1Var, dl0.j<h10.f> jVar) {
        return new w1(k1Var, jVar);
    }

    public static h10.h c(k1 k1Var, h10.f fVar) {
        return (h10.h) dl0.i.e(k1Var.K(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h10.h get() {
        return c(this.module, (h10.f) this.contentSquareEnablementPolicyProvider.get());
    }
}
