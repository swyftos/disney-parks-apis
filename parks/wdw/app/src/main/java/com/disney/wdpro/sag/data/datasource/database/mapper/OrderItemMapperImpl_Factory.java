package com.disney.wdpro.sag.data.datasource.database.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes27.dex */
public final class OrderItemMapperImpl_Factory implements e<OrderItemMapperImpl> {

    private static final class InstanceHolder {
        static final OrderItemMapperImpl_Factory INSTANCE = new OrderItemMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OrderItemMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrderItemMapperImpl newInstance() {
        return new OrderItemMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderItemMapperImpl m69get() {
        return newInstance();
    }
}
