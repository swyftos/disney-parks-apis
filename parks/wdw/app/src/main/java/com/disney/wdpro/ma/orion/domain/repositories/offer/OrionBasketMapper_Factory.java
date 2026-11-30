package com.disney.wdpro.ma.orion.domain.repositories.offer;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionBasketMapper_Factory implements e<OrionBasketMapper> {
    private final j<OrionCommerceInputMapper> commerceInputMapperProvider;

    private OrionBasketMapper_Factory(j<OrionCommerceInputMapper> jVar) {
        this.commerceInputMapperProvider = jVar;
    }

    public static OrionBasketMapper_Factory create(j<OrionCommerceInputMapper> jVar) {
        return new OrionBasketMapper_Factory(jVar);
    }

    public static OrionBasketMapper newInstance(OrionCommerceInputMapper orionCommerceInputMapper) {
        return new OrionBasketMapper(orionCommerceInputMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBasketMapper m60get() {
        return newInstance((OrionCommerceInputMapper) this.commerceInputMapperProvider.get());
    }
}
