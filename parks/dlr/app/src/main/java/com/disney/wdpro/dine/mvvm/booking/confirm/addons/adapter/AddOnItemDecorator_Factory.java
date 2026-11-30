package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnItemDecorator_Factory implements e<AddOnItemDecorator> {

    private static final class InstanceHolder {
        static final AddOnItemDecorator_Factory INSTANCE = new AddOnItemDecorator_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnItemDecorator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnItemDecorator newInstance() {
        return new AddOnItemDecorator();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnItemDecorator m108get() {
        return newInstance();
    }
}
