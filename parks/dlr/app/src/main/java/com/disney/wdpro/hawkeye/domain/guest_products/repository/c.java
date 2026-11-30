package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.Product;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements tk0.e<b> {
    private final j<xt.a> apiClientProvider;
    private final j<ModelMapper<Product, HawkeyeGuestProduct>> mapperProvider;

    private c(j<xt.a> jVar, j<ModelMapper<Product, HawkeyeGuestProduct>> jVar2) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static c a(j<xt.a> jVar, j<ModelMapper<Product, HawkeyeGuestProduct>> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(xt.a aVar, ModelMapper<Product, HawkeyeGuestProduct> modelMapper) {
        return new b(aVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((xt.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
