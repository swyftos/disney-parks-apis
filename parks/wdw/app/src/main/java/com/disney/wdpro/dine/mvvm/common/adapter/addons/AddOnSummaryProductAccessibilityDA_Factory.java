package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public AddOnSummaryProductAccessibilityDA m281get() {
        return newInstance();
    }
}
