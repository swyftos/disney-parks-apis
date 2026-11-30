package xv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class r implements tk0.e<wv.a> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final p module;
    private final tk0.j<tq.b<pr.b>> screenContentRepositoryProvider;

    private r(p pVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<tq.b<pr.b>> jVar2) {
        this.module = pVar;
        this.crashHelperProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
    }

    public static r a(p pVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<tq.b<pr.b>> jVar2) {
        return new r(pVar, jVar, jVar2);
    }

    public static wv.a c(p pVar, com.disney.wdpro.analytics.o oVar, tq.b<pr.b> bVar) {
        return (wv.a) tk0.i.e(pVar.b(oVar, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wv.a get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (tq.b) this.screenContentRepositoryProvider.get());
    }
}
