package kv;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<ModelMapper<x, HawkeyeProduct>> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final a module;

    private d(a aVar, tk0.j<com.disney.wdpro.analytics.o> jVar) {
        this.module = aVar;
        this.crashHelperProvider = jVar;
    }

    public static d a(a aVar, tk0.j<com.disney.wdpro.analytics.o> jVar) {
        return new d(aVar, jVar);
    }

    public static ModelMapper<x, HawkeyeProduct> c(a aVar, com.disney.wdpro.analytics.o oVar) {
        return (ModelMapper) tk0.i.e(aVar.c(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<x, HawkeyeProduct> get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
