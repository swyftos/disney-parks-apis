package com.disney.wdpro.hawkeye.domain.products.repository;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import jm0.j;
import su.z;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<c> {
    private final j<ku.a> apiClientProvider;
    private final j<ModelMapper<z, List<HawkeyeProduct>>> mapperProvider;

    private d(j<ku.a> jVar, j<ModelMapper<z, List<HawkeyeProduct>>> jVar2) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static d a(j<ku.a> jVar, j<ModelMapper<z, List<HawkeyeProduct>>> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(ku.a aVar, ModelMapper<z, List<HawkeyeProduct>> modelMapper) {
        return new c(aVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((ku.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
