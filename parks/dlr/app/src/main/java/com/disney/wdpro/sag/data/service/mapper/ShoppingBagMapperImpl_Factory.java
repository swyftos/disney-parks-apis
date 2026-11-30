package com.disney.wdpro.sag.data.service.mapper;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ShoppingBagMapperImpl_Factory implements e<ShoppingBagMapperImpl> {
    private final j<CheckoutItemMapper> checkoutItemMapperProvider;

    private ShoppingBagMapperImpl_Factory(j<CheckoutItemMapper> jVar) {
        this.checkoutItemMapperProvider = jVar;
    }

    public static ShoppingBagMapperImpl_Factory create(j<CheckoutItemMapper> jVar) {
        return new ShoppingBagMapperImpl_Factory(jVar);
    }

    public static ShoppingBagMapperImpl newInstance(CheckoutItemMapper checkoutItemMapper) {
        return new ShoppingBagMapperImpl(checkoutItemMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShoppingBagMapperImpl m188get() {
        return newInstance((CheckoutItemMapper) this.checkoutItemMapperProvider.get());
    }
}
