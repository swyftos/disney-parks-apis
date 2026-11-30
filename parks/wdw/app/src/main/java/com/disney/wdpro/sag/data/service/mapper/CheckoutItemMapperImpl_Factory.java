package com.disney.wdpro.sag.data.service.mapper;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class CheckoutItemMapperImpl_Factory implements e<CheckoutItemMapperImpl> {
    private final j<SignedShoppingBagMapper> bagMapperProvider;

    private CheckoutItemMapperImpl_Factory(j<SignedShoppingBagMapper> jVar) {
        this.bagMapperProvider = jVar;
    }

    public static CheckoutItemMapperImpl_Factory create(j<SignedShoppingBagMapper> jVar) {
        return new CheckoutItemMapperImpl_Factory(jVar);
    }

    public static CheckoutItemMapperImpl newInstance(SignedShoppingBagMapper signedShoppingBagMapper) {
        return new CheckoutItemMapperImpl(signedShoppingBagMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutItemMapperImpl m88get() {
        return newInstance((SignedShoppingBagMapper) this.bagMapperProvider.get());
    }
}
