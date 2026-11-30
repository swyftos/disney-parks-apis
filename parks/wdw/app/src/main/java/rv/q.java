package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class q implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> mbpConfigurationRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.b> mbpTokensRepositoryProvider;
    private final m module;
    private final jm0.j<bt.b> reporterProvider;

    private q(m mVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.b> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<bt.b> jVar5) {
        this.module = mVar;
        this.headlessProvider = jVar;
        this.mbpTokensRepositoryProvider = jVar2;
        this.mbpConfigurationRepositoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.reporterProvider = jVar5;
    }

    public static q a(m mVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.b> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<bt.b> jVar5) {
        return new q(mVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k c(m mVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.media.mbp.repository.b bVar, com.disney.wdpro.hawkeye.domain.media.mbp.repository.a aVar, com.disney.wdpro.analytics.o oVar, bt.b bVar2) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k) jm0.i.e(mVar.d(cVar, bVar, aVar, oVar, bVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.repository.b) this.mbpTokensRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.repository.a) this.mbpConfigurationRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (bt.b) this.reporterProvider.get());
    }
}
