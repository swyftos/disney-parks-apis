package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryProductAccessibilityDA_Factory implements e<AddOnSummaryProductAccessibilityDA> {

    private static final class InstanceHolder {
        static final AddOnSummaryProductAccessibilityDA_Factory INSTANCE = new AddOnSummaryProductAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryProductAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryProductAccessibilityDA newInstance() {
        return new AddOnSummaryProductAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductAccessibilityDA m225get() {
        return newInstance();
    }
}
