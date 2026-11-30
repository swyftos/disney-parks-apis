package com.disney.wdpro.hawkeye.domain.link.repository;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.j;
import su.d;
import ts.HawkeyeClaimableProduct;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements e<b> {
    private final j<ku.a> apiClientProvider;
    private final j<ModelMapper<d, HawkeyeClaimableProduct>> modelMapperProvider;

    private c(j<ku.a> jVar, j<ModelMapper<d, HawkeyeClaimableProduct>> jVar2) {
        this.apiClientProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static c a(j<ku.a> jVar, j<ModelMapper<d, HawkeyeClaimableProduct>> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(ku.a aVar, ModelMapper<d, HawkeyeClaimableProduct> modelMapper) {
        return new b(aVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ku.a) this.apiClientProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
