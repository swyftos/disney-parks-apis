package zw;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<fv.c> {
    private final j module;
    private final jm0.j<fv.a> reporterImplProvider;

    private m(j jVar, jm0.j<fv.a> jVar2) {
        this.module = jVar;
        this.reporterImplProvider = jVar2;
    }

    public static m a(j jVar, jm0.j<fv.a> jVar2) {
        return new m(jVar, jVar2);
    }

    public static fv.c c(j jVar, fv.a aVar) {
        return (fv.c) jm0.i.e(jVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fv.c get() {
        return c(this.module, (fv.a) this.reporterImplProvider.get());
    }
}
