package gx;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements jm0.e<bt.f> {
    private final s module;
    private final jm0.j<fv.d> reporterProvider;

    private v(s sVar, jm0.j<fv.d> jVar) {
        this.module = sVar;
        this.reporterProvider = jVar;
    }

    public static v a(s sVar, jm0.j<fv.d> jVar) {
        return new v(sVar, jVar);
    }

    public static bt.f c(s sVar, fv.d dVar) {
        return (bt.f) jm0.i.e(sVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.f get() {
        return c(this.module, (fv.d) this.reporterProvider.get());
    }
}
