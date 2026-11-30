package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h7 implements dl0.e<s20.a> {
    private final e7 module;
    private final dl0.j<pv.r> moreFeatureItemsProvider;

    private h7(e7 e7Var, dl0.j<pv.r> jVar) {
        this.module = e7Var;
        this.moreFeatureItemsProvider = jVar;
    }

    public static h7 a(e7 e7Var, dl0.j<pv.r> jVar) {
        return new h7(e7Var, jVar);
    }

    public static s20.a c(e7 e7Var, pv.r rVar) {
        return (s20.a) dl0.i.e(e7Var.c(rVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s20.a get() {
        return c(this.module, (pv.r) this.moreFeatureItemsProvider.get());
    }
}
