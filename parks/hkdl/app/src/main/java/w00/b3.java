package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b3 implements dl0.e<o10.b> {
    private final dl0.j<p10.e> locationSourceProvider;
    private final k1 module;

    private b3(k1 k1Var, dl0.j<p10.e> jVar) {
        this.module = k1Var;
        this.locationSourceProvider = jVar;
    }

    public static b3 a(k1 k1Var, dl0.j<p10.e> jVar) {
        return new b3(k1Var, jVar);
    }

    public static o10.b c(k1 k1Var, p10.e eVar) {
        return (o10.b) dl0.i.e(k1Var.p0(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10.b get() {
        return c(this.module, (p10.e) this.locationSourceProvider.get());
    }
}
