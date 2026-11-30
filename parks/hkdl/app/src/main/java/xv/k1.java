package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k1 implements dl0.e<q10.a> {
    private final j1 module;

    private k1(j1 j1Var) {
        this.module = j1Var;
    }

    public static k1 a(j1 j1Var) {
        return new k1(j1Var);
    }

    public static q10.a c(j1 j1Var) {
        return (q10.a) dl0.i.e(j1Var.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q10.a get() {
        return c(this.module);
    }
}
