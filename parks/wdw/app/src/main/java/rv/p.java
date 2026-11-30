package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class p implements jm0.e<bt.b> {
    private final m module;
    private final jm0.j<fv.h> reporterProvider;

    private p(m mVar, jm0.j<fv.h> jVar) {
        this.module = mVar;
        this.reporterProvider = jVar;
    }

    public static p a(m mVar, jm0.j<fv.h> jVar) {
        return new p(mVar, jVar);
    }

    public static bt.b c(m mVar, fv.h hVar) {
        return (bt.b) jm0.i.e(mVar.c(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.b get() {
        return c(this.module, (fv.h) this.reporterProvider.get());
    }
}
