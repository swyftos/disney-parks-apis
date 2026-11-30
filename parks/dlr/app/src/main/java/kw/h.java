package kw;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> {
    private final j<o> crashHelperProvider;
    private final j<MADispatchers> dispatchersProvider;
    private final a module;
    private final j<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> productRepositoryProvider;
    private final j<os.a> reporterProvider;

    private h(a aVar, j<MADispatchers> jVar, j<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> jVar2, j<o> jVar3, j<os.a> jVar4) {
        this.module = aVar;
        this.dispatchersProvider = jVar;
        this.productRepositoryProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.reporterProvider = jVar4;
    }

    public static h a(a aVar, j<MADispatchers> jVar, j<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> jVar2, j<o> jVar3, j<os.a> jVar4) {
        return new h(aVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d c(a aVar, MADispatchers mADispatchers, com.disney.wdpro.hawkeye.domain.guest_products.repository.g gVar, o oVar, os.a aVar2) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d) i.e(aVar.g(mADispatchers, gVar, oVar, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (com.disney.wdpro.hawkeye.domain.guest_products.repository.g) this.productRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (os.a) this.reporterProvider.get());
    }
}
