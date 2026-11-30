package ew;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes32.dex */
public final class o implements tk0.e<com.disney.wdpro.hawkeye.domain.products.repository.e> {
    private final tk0.j<xt.a> apiClientProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<ModelMapper<fu.x, HawkeyeProduct>> mapperProvider;
    private final l module;

    private o(l lVar, tk0.j<xt.a> jVar, tk0.j<ModelMapper<fu.x, HawkeyeProduct>> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<MADispatchers> jVar4) {
        this.module = lVar;
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.dispatchersProvider = jVar4;
    }

    public static o a(l lVar, tk0.j<xt.a> jVar, tk0.j<ModelMapper<fu.x, HawkeyeProduct>> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<MADispatchers> jVar4) {
        return new o(lVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.hawkeye.domain.products.repository.e c(l lVar, xt.a aVar, ModelMapper<fu.x, HawkeyeProduct> modelMapper, com.disney.wdpro.analytics.o oVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.products.repository.e) tk0.i.e(lVar.c(aVar, modelMapper, oVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.repository.e get() {
        return c(this.module, (xt.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
