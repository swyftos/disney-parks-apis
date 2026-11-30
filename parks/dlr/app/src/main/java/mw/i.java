package mw;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<com.disney.wdpro.hawkeye.domain.products.repository.e> {
    private final tk0.j<xt.a> apiClientProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<ModelMapper<x, HawkeyeProduct>> mapperProvider;
    private final e module;

    private i(e eVar, tk0.j<xt.a> jVar, tk0.j<ModelMapper<x, HawkeyeProduct>> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<MADispatchers> jVar4) {
        this.module = eVar;
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.dispatchersProvider = jVar4;
    }

    public static i a(e eVar, tk0.j<xt.a> jVar, tk0.j<ModelMapper<x, HawkeyeProduct>> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<MADispatchers> jVar4) {
        return new i(eVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.hawkeye.domain.products.repository.e c(e eVar, xt.a aVar, ModelMapper<x, HawkeyeProduct> modelMapper, com.disney.wdpro.analytics.o oVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.products.repository.e) tk0.i.e(eVar.d(aVar, modelMapper, oVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.repository.e get() {
        return c(this.module, (xt.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
