package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a1 implements dl0.e<l10.a.a> {
    private final dl0.j<vv.e> implProvider;
    private final x0 module;

    private a1(x0 x0Var, dl0.j<vv.e> jVar) {
        this.module = x0Var;
        this.implProvider = jVar;
    }

    public static a1 a(x0 x0Var, dl0.j<vv.e> jVar) {
        return new a1(x0Var, jVar);
    }

    public static l10.a.a c(x0 x0Var, vv.e eVar) {
        return (l10.a.a) dl0.i.e(x0Var.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l10.a.a get() {
        return c(this.module, (vv.e) this.implProvider.get());
    }
}
