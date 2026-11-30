package pv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class a0 implements tk0.e<os.c> {
    private final tk0.j<su.d> manageReporterProvider;
    private final x module;

    private a0(x xVar, tk0.j<su.d> jVar) {
        this.module = xVar;
        this.manageReporterProvider = jVar;
    }

    public static a0 a(x xVar, tk0.j<su.d> jVar) {
        return new a0(xVar, jVar);
    }

    public static os.c c(x xVar, su.d dVar) {
        return (os.c) tk0.i.e(xVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.c get() {
        return c(this.module, (su.d) this.manageReporterProvider.get());
    }
}
