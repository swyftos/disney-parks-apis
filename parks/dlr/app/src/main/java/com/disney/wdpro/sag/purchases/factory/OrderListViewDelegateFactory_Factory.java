package com.disney.wdpro.sag.purchases.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class OrderListViewDelegateFactory_Factory implements e<OrderListViewDelegateFactory> {

    private static final class InstanceHolder {
        static final OrderListViewDelegateFactory_Factory INSTANCE = new OrderListViewDelegateFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static OrderListViewDelegateFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrderListViewDelegateFactory newInstance() {
        return new OrderListViewDelegateFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderListViewDelegateFactory m280get() {
        return newInstance();
    }
}
