package kw;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c> connectWithRetryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.a> getFirmwareImageUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final d module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> uploadNewMbpThemeToBandProvider;

    private e(d dVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar2, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.a> jVar4, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c> jVar5) {
        this.module = dVar;
        this.crashHelperProvider = jVar;
        this.uploadNewMbpThemeToBandProvider = jVar2;
        this.headlessProvider = jVar3;
        this.getFirmwareImageUseCaseProvider = jVar4;
        this.connectWithRetryProvider = jVar5;
    }

    public static e a(d dVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar2, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.a> jVar4, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c> jVar5) {
        return new e(dVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e c(d dVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.domain.mbp.update.b bVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.mbp.update.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c cVar2) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e) jm0.i.e(dVar.a(oVar, bVar, cVar, aVar, cVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.mbp.update.b) this.uploadNewMbpThemeToBandProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (com.disney.wdpro.hawkeye.domain.mbp.update.a) this.getFirmwareImageUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c) this.connectWithRetryProvider.get());
    }
}
