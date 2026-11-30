package com.disney.wdpro.ma.orion.domain.repositories.pam.payment;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionCommerceInputMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOrderInformationFromOrderResponseMapper_Factory implements e<OrionOrderInformationFromOrderResponseMapper> {
    private final j<OrionCommerceInputMapper> commerceInputMapperProvider;
    private final j<x> timeProvider;

    private OrionOrderInformationFromOrderResponseMapper_Factory(j<OrionCommerceInputMapper> jVar, j<x> jVar2) {
        this.commerceInputMapperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static OrionOrderInformationFromOrderResponseMapper_Factory create(j<OrionCommerceInputMapper> jVar, j<x> jVar2) {
        return new OrionOrderInformationFromOrderResponseMapper_Factory(jVar, jVar2);
    }

    public static OrionOrderInformationFromOrderResponseMapper newInstance(OrionCommerceInputMapper orionCommerceInputMapper, x xVar) {
        return new OrionOrderInformationFromOrderResponseMapper(orionCommerceInputMapper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationFromOrderResponseMapper m69get() {
        return newInstance((OrionCommerceInputMapper) this.commerceInputMapperProvider.get(), (x) this.timeProvider.get());
    }
}
