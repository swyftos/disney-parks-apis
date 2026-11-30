package com.disney.wdpro.hawkeye.domain.products.repository;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.ProductsResponse;
import java.util.List;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class d implements tk0.e<c> {
    private final j<xt.a> apiClientProvider;
    private final j<ModelMapper<ProductsResponse, List<HawkeyeProduct>>> mapperProvider;

    private d(j<xt.a> jVar, j<ModelMapper<ProductsResponse, List<HawkeyeProduct>>> jVar2) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static d a(j<xt.a> jVar, j<ModelMapper<ProductsResponse, List<HawkeyeProduct>>> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(xt.a aVar, ModelMapper<ProductsResponse, List<HawkeyeProduct>> modelMapper) {
        return new c(aVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((xt.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
