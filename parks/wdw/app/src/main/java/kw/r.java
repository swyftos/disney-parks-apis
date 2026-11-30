package kw;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements jm0.e<jw.a> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final p module;
    private final jm0.j<hr.b<ds.b>> screenContentRepositoryProvider;

    private r(p pVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<hr.b<ds.b>> jVar2) {
        this.module = pVar;
        this.crashHelperProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
    }

    public static r a(p pVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<hr.b<ds.b>> jVar2) {
        return new r(pVar, jVar, jVar2);
    }

    public static jw.a c(p pVar, com.disney.wdpro.analytics.o oVar, hr.b<ds.b> bVar) {
        return (jw.a) jm0.i.e(pVar.b(oVar, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jw.a get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (hr.b) this.screenContentRepositoryProvider.get());
    }
}
