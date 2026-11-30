package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class n implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.token.a> {
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> mbpConfigurationRepositoryProvider;
    private final m module;

    private n(m mVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        this.module = mVar;
        this.mbpConfigurationRepositoryProvider = jVar;
        this.headlessProvider = jVar2;
    }

    public static n a(m mVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        return new n(mVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.token.a c(m mVar, com.disney.wdpro.hawkeye.domain.media.mbp.repository.a aVar, com.disney.wdpro.hawkeye.headless.api.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.token.a) jm0.i.e(mVar.a(aVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.token.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.repository.a) this.mbpConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get());
    }
}
