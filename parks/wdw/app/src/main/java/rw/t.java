package rw;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements jm0.e<fv.c> {
    private final q module;
    private final jm0.j<fv.a> reporterImplProvider;

    private t(q qVar, jm0.j<fv.a> jVar) {
        this.module = qVar;
        this.reporterImplProvider = jVar;
    }

    public static t a(q qVar, jm0.j<fv.a> jVar) {
        return new t(qVar, jVar);
    }

    public static fv.c c(q qVar, fv.a aVar) {
        return (fv.c) jm0.i.e(qVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fv.c get() {
        return c(this.module, (fv.a) this.reporterImplProvider.get());
    }
}
