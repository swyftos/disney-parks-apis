package com.disney.wdpro.sag.data.datasource.database.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class OrderMapperImpl_Factory implements e<OrderMapperImpl> {

    private static final class InstanceHolder {
        static final OrderMapperImpl_Factory INSTANCE = new OrderMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OrderMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrderMapperImpl newInstance() {
        return new OrderMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderMapperImpl m169get() {
        return newInstance();
    }
}
