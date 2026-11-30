package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class o implements jm0.e<bt.e> {
    private final m module;
    private final jm0.j<fv.h> reporterProvider;

    private o(m mVar, jm0.j<fv.h> jVar) {
        this.module = mVar;
        this.reporterProvider = jVar;
    }

    public static o a(m mVar, jm0.j<fv.h> jVar) {
        return new o(mVar, jVar);
    }

    public static bt.e c(m mVar, fv.h hVar) {
        return (bt.e) jm0.i.e(mVar.b(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.e get() {
        return c(this.module, (fv.h) this.reporterProvider.get());
    }
}
