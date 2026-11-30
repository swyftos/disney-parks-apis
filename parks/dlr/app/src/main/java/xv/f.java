package xv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final d module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> uploadNewMbpThemeToBandProvider;

    private f(d dVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar2) {
        this.module = dVar;
        this.crashHelperProvider = jVar;
        this.uploadNewMbpThemeToBandProvider = jVar2;
    }

    public static f a(d dVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar2) {
        return new f(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b c(d dVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.domain.mbp.update.b bVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b) tk0.i.e(dVar.b(oVar, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.mbp.update.b) this.uploadNewMbpThemeToBandProvider.get());
    }
}
