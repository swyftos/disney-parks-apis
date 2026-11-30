package tw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class v implements tk0.e<os.e> {
    private final s module;
    private final tk0.j<su.d> reporterProvider;

    private v(s sVar, tk0.j<su.d> jVar) {
        this.module = sVar;
        this.reporterProvider = jVar;
    }

    public static v a(s sVar, tk0.j<su.d> jVar) {
        return new v(sVar, jVar);
    }

    public static os.e c(s sVar, su.d dVar) {
        return (os.e) tk0.i.e(sVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.e get() {
        return c(this.module, (su.d) this.reporterProvider.get());
    }
}
