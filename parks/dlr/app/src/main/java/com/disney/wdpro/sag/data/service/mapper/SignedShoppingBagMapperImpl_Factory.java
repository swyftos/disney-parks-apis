package com.disney.wdpro.sag.data.service.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class SignedShoppingBagMapperImpl_Factory implements e<SignedShoppingBagMapperImpl> {

    private static final class InstanceHolder {
        static final SignedShoppingBagMapperImpl_Factory INSTANCE = new SignedShoppingBagMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SignedShoppingBagMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignedShoppingBagMapperImpl newInstance() {
        return new SignedShoppingBagMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SignedShoppingBagMapperImpl m189get() {
        return newInstance();
    }
}
