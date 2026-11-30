package com.disney.wdpro.ma.orion.domain.repositories.order.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionCommerceInputMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusV2CheckoutResponseMapper_Factory implements e<OrionGeniePlusV2CheckoutResponseMapper> {
    private final j<OrionCommerceInputMapper> commerceInputMapperProvider;
    private final j<x> timeProvider;

    private OrionGeniePlusV2CheckoutResponseMapper_Factory(j<OrionCommerceInputMapper> jVar, j<x> jVar2) {
        this.commerceInputMapperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static OrionGeniePlusV2CheckoutResponseMapper_Factory create(j<OrionCommerceInputMapper> jVar, j<x> jVar2) {
        return new OrionGeniePlusV2CheckoutResponseMapper_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusV2CheckoutResponseMapper newInstance(OrionCommerceInputMapper orionCommerceInputMapper, x xVar) {
        return new OrionGeniePlusV2CheckoutResponseMapper(orionCommerceInputMapper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2CheckoutResponseMapper m68get() {
        return newInstance((OrionCommerceInputMapper) this.commerceInputMapperProvider.get(), (x) this.timeProvider.get());
    }
}
