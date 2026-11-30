package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryProductDecorator_Factory implements e<AddOnSummaryProductDecorator> {

    private static final class InstanceHolder {
        static final AddOnSummaryProductDecorator_Factory INSTANCE = new AddOnSummaryProductDecorator_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryProductDecorator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryProductDecorator newInstance() {
        return new AddOnSummaryProductDecorator();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductDecorator m227get() {
        return newInstance();
    }
}
