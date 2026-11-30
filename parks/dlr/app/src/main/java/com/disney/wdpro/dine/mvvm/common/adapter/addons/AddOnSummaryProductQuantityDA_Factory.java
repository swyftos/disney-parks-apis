package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryProductQuantityDA_Factory implements e<AddOnSummaryProductQuantityDA> {

    private static final class InstanceHolder {
        static final AddOnSummaryProductQuantityDA_Factory INSTANCE = new AddOnSummaryProductQuantityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryProductQuantityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryProductQuantityDA newInstance() {
        return new AddOnSummaryProductQuantityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductQuantityDA m230get() {
        return newInstance();
    }
}
