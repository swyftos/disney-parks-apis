package com.disney.wdpro.hawkeye.domain.link.repository;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fs.HawkeyeClaimableProduct;
import fu.ClaimableProduct;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements e<b> {
    private final j<xt.a> apiClientProvider;
    private final j<ModelMapper<ClaimableProduct, HawkeyeClaimableProduct>> modelMapperProvider;

    private c(j<xt.a> jVar, j<ModelMapper<ClaimableProduct, HawkeyeClaimableProduct>> jVar2) {
        this.apiClientProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static c a(j<xt.a> jVar, j<ModelMapper<ClaimableProduct, HawkeyeClaimableProduct>> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(xt.a aVar, ModelMapper<ClaimableProduct, HawkeyeClaimableProduct> modelMapper) {
        return new b(aVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((xt.a) this.apiClientProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
