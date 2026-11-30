package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class p1 implements dl0.e<q70.v> {
    private final dl0.j<p000p20.a> implProvider;
    private final k1 module;

    private p1(k1 k1Var, dl0.j<p000p20.a> jVar) {
        this.module = k1Var;
        this.implProvider = jVar;
    }

    public static p1 a(k1 k1Var, dl0.j<p000p20.a> jVar) {
        return new p1(k1Var, jVar);
    }

    public static q70.v c(k1 k1Var, p000p20.a aVar) {
        return (q70.v) dl0.i.e(k1Var.D(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q70.v get() {
        return c(this.module, (p000p20.a) this.implProvider.get());
    }
}
