package ev;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: classes31.dex */
public final class n implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k> {
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final tk0.j<hs.a> mbpConfigurationRepositoryProvider;
    private final tk0.j<hs.b> mbpTokensRepositoryProvider;
    private final l module;
    private final tk0.j<os.b> reporterProvider;

    private n(l lVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, tk0.j<hs.b> jVar2, tk0.j<hs.a> jVar3, tk0.j<o> jVar4, tk0.j<os.b> jVar5) {
        this.module = lVar;
        this.headlessProvider = jVar;
        this.mbpTokensRepositoryProvider = jVar2;
        this.mbpConfigurationRepositoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.reporterProvider = jVar5;
    }

    public static n a(l lVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, tk0.j<hs.b> jVar2, tk0.j<hs.a> jVar3, tk0.j<o> jVar4, tk0.j<os.b> jVar5) {
        return new n(lVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k c(l lVar, com.disney.wdpro.hawkeye.headless.api.c cVar, hs.b bVar, hs.a aVar, o oVar, os.b bVar2) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k) tk0.i.e(lVar.b(cVar, bVar, aVar, oVar, bVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (hs.b) this.mbpTokensRepositoryProvider.get(), (hs.a) this.mbpConfigurationRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (os.b) this.reporterProvider.get());
    }
}
