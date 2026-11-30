package dy;

/* JADX INFO: loaded from: classes32.dex */
public final class d implements tk0.e<os.a> {
    private final a module;
    private final tk0.j<su.d> reporterProvider;

    private d(a aVar, tk0.j<su.d> jVar) {
        this.module = aVar;
        this.reporterProvider = jVar;
    }

    public static d a(a aVar, tk0.j<su.d> jVar) {
        return new d(aVar, jVar);
    }

    public static os.a c(a aVar, su.d dVar) {
        return (os.a) tk0.i.e(aVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.a get() {
        return c(this.module, (su.d) this.reporterProvider.get());
    }
}
