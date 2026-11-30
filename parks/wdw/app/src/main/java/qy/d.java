package qy;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<bt.a> {
    private final a module;
    private final jm0.j<fv.d> reporterProvider;

    private d(a aVar, jm0.j<fv.d> jVar) {
        this.module = aVar;
        this.reporterProvider = jVar;
    }

    public static d a(a aVar, jm0.j<fv.d> jVar) {
        return new d(aVar, jVar);
    }

    public static bt.a c(a aVar, fv.d dVar) {
        return (bt.a) jm0.i.e(aVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.a get() {
        return c(this.module, (fv.d) this.reporterProvider.get());
    }
}
