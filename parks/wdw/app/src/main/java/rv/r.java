package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class r implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.token.e> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.token.a> getMbpWithTokensExpiringProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final m module;
    private final jm0.j<bt.e> reporterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> tokensDaoProvider;

    private r(m mVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.token.a> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<bt.e> jVar5) {
        this.module = mVar;
        this.headlessProvider = jVar;
        this.tokensDaoProvider = jVar2;
        this.getMbpWithTokensExpiringProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.reporterProvider = jVar5;
    }

    public static r a(m mVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.token.a> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<bt.e> jVar5) {
        return new r(mVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.token.e c(m mVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.media.mbp.db.b bVar, com.disney.wdpro.hawkeye.domain.media.mbp.token.a aVar, com.disney.wdpro.analytics.o oVar, bt.e eVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.token.e) jm0.i.e(mVar.e(cVar, bVar, aVar, oVar, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.token.e get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.db.b) this.tokensDaoProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.token.a) this.getMbpWithTokensExpiringProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (bt.e) this.reporterProvider.get());
    }
}
