package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryFooterAccessibilityViewBinder_Factory implements e<AddOnSummaryFooterAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final AddOnSummaryFooterAccessibilityViewBinder_Factory INSTANCE = new AddOnSummaryFooterAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryFooterAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryFooterAccessibilityViewBinder newInstance() {
        return new AddOnSummaryFooterAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryFooterAccessibilityViewBinder m221get() {
        return newInstance();
    }
}
