package ev;

/* JADX INFO: loaded from: classes31.dex */
public final class m implements tk0.e<os.b> {
    private final l module;
    private final tk0.j<su.h> reporterProvider;

    private m(l lVar, tk0.j<su.h> jVar) {
        this.module = lVar;
        this.reporterProvider = jVar;
    }

    public static m a(l lVar, tk0.j<su.h> jVar) {
        return new m(lVar, jVar);
    }

    public static os.b c(l lVar, su.h hVar) {
        return (os.b) tk0.i.e(lVar.a(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.b get() {
        return c(this.module, (su.h) this.reporterProvider.get());
    }
}
