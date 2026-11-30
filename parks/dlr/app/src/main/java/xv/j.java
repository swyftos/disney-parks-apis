package xv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c> connectWithRetryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.a> getFirmwareImageUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final d module;

    private j(d dVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.a> jVar3, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c> jVar4) {
        this.module = dVar;
        this.crashHelperProvider = jVar;
        this.headlessProvider = jVar2;
        this.getFirmwareImageUseCaseProvider = jVar3;
        this.connectWithRetryProvider = jVar4;
    }

    public static j a(d dVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.a> jVar3, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c> jVar4) {
        return new j(dVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h c(d dVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.mbp.update.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c cVar2) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h) tk0.i.e(dVar.f(oVar, cVar, aVar, cVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (com.disney.wdpro.hawkeye.domain.mbp.update.a) this.getFirmwareImageUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c) this.connectWithRetryProvider.get());
    }
}
