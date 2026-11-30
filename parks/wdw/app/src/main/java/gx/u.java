package gx;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements jm0.e<bt.c> {
    private final jm0.j<fv.d> manageReporterProvider;
    private final s module;

    private u(s sVar, jm0.j<fv.d> jVar) {
        this.module = sVar;
        this.manageReporterProvider = jVar;
    }

    public static u a(s sVar, jm0.j<fv.d> jVar) {
        return new u(sVar, jVar);
    }

    public static bt.c c(s sVar, fv.d dVar) {
        return (bt.c) jm0.i.e(sVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.c get() {
        return c(this.module, (fv.d) this.manageReporterProvider.get());
    }
}
