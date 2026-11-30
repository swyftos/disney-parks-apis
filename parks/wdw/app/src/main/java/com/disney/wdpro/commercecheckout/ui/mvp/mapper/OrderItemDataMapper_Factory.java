package com.disney.wdpro.commercecheckout.ui.mvp.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes35.dex */
public final class OrderItemDataMapper_Factory implements e<OrderItemDataMapper> {

    private static final class InstanceHolder {
        static final OrderItemDataMapper_Factory INSTANCE = new OrderItemDataMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrderItemDataMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrderItemDataMapper newInstance() {
        return new OrderItemDataMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderItemDataMapper m82get() {
        return newInstance();
    }
}
