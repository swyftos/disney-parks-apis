package com.disney.wdpro.ma.orion.ui.review.common.commerce;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionBasketCommerceMapper_Factory implements e<OrionBasketCommerceMapper> {
    private final j<OrionCommerceConfiguration> orionCommerceConfigurationProvider;

    private OrionBasketCommerceMapper_Factory(j<OrionCommerceConfiguration> jVar) {
        this.orionCommerceConfigurationProvider = jVar;
    }

    public static OrionBasketCommerceMapper_Factory create(j<OrionCommerceConfiguration> jVar) {
        return new OrionBasketCommerceMapper_Factory(jVar);
    }

    public static OrionBasketCommerceMapper newInstance(OrionCommerceConfiguration orionCommerceConfiguration) {
        return new OrionBasketCommerceMapper(orionCommerceConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBasketCommerceMapper m812get() {
        return newInstance((OrionCommerceConfiguration) this.orionCommerceConfigurationProvider.get());
    }
}
