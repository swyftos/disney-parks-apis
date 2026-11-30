package tw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class u implements tk0.e<os.c> {
    private final tk0.j<su.d> manageReporterProvider;
    private final s module;

    private u(s sVar, tk0.j<su.d> jVar) {
        this.module = sVar;
        this.manageReporterProvider = jVar;
    }

    public static u a(s sVar, tk0.j<su.d> jVar) {
        return new u(sVar, jVar);
    }

    public static os.c c(s sVar, su.d dVar) {
        return (os.c) tk0.i.e(sVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.c get() {
        return c(this.module, (su.d) this.manageReporterProvider.get());
    }
}
