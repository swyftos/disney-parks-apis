package dy;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes32.dex */
public final class q implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final p module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> productRepositoryProvider;
    private final tk0.j<os.a> reporterProvider;

    private q(p pVar, tk0.j<MADispatchers> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<os.a> jVar4) {
        this.module = pVar;
        this.dispatchersProvider = jVar;
        this.productRepositoryProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.reporterProvider = jVar4;
    }

    public static q a(p pVar, tk0.j<MADispatchers> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<os.a> jVar4) {
        return new q(pVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d c(p pVar, MADispatchers mADispatchers, com.disney.wdpro.hawkeye.domain.guest_products.repository.g gVar, com.disney.wdpro.analytics.o oVar, os.a aVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d) tk0.i.e(pVar.a(mADispatchers, gVar, oVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (com.disney.wdpro.hawkeye.domain.guest_products.repository.g) this.productRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (os.a) this.reporterProvider.get());
    }
}
