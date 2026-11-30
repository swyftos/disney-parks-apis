package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.j;
import su.x;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements jm0.e<b> {
    private final j<ku.a> apiClientProvider;
    private final j<ModelMapper<x, HawkeyeGuestProduct>> mapperProvider;

    private c(j<ku.a> jVar, j<ModelMapper<x, HawkeyeGuestProduct>> jVar2) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static c a(j<ku.a> jVar, j<ModelMapper<x, HawkeyeGuestProduct>> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(ku.a aVar, ModelMapper<x, HawkeyeGuestProduct> modelMapper) {
        return new b(aVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ku.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
