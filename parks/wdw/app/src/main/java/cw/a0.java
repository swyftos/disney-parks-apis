package cw;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements jm0.e<bt.c> {
    private final jm0.j<fv.d> manageReporterProvider;
    private final x module;

    private a0(x xVar, jm0.j<fv.d> jVar) {
        this.module = xVar;
        this.manageReporterProvider = jVar;
    }

    public static a0 a(x xVar, jm0.j<fv.d> jVar) {
        return new a0(xVar, jVar);
    }

    public static bt.c c(x xVar, fv.d dVar) {
        return (bt.c) jm0.i.e(xVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.c get() {
        return c(this.module, (fv.d) this.manageReporterProvider.get());
    }
}
