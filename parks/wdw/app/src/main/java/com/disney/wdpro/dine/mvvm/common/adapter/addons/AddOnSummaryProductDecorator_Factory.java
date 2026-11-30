package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public AddOnSummaryProductDecorator m284get() {
        return newInstance();
    }
}
