package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n3 implements dl0.e<zo.b> {
    private final k1 module;
    private final dl0.j<h10.a> screenReporterProvider;

    private n3(k1 k1Var, dl0.j<h10.a> jVar) {
        this.module = k1Var;
        this.screenReporterProvider = jVar;
    }

    public static n3 a(k1 k1Var, dl0.j<h10.a> jVar) {
        return new n3(k1Var, jVar);
    }

    public static zo.b c(k1 k1Var, h10.a aVar) {
        return (zo.b) dl0.i.e(k1Var.B0(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zo.b get() {
        return c(this.module, (h10.a) this.screenReporterProvider.get());
    }
}
