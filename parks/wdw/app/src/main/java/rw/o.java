package rw;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<com.disney.wdpro.hawkeye.domain.products.repository.e> {
    private final jm0.j<ku.a> apiClientProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final jm0.j<ModelMapper<su.x, HawkeyeProduct>> mapperProvider;
    private final l module;

    private o(l lVar, jm0.j<ku.a> jVar, jm0.j<ModelMapper<su.x, HawkeyeProduct>> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3, jm0.j<MADispatchers> jVar4) {
        this.module = lVar;
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.dispatchersProvider = jVar4;
    }

    public static o a(l lVar, jm0.j<ku.a> jVar, jm0.j<ModelMapper<su.x, HawkeyeProduct>> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3, jm0.j<MADispatchers> jVar4) {
        return new o(lVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.hawkeye.domain.products.repository.e c(l lVar, ku.a aVar, ModelMapper<su.x, HawkeyeProduct> modelMapper, com.disney.wdpro.analytics.o oVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.products.repository.e) jm0.i.e(lVar.c(aVar, modelMapper, oVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.repository.e get() {
        return c(this.module, (ku.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
