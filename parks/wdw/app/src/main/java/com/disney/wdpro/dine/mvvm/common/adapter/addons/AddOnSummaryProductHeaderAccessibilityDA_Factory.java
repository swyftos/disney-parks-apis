package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnSummaryProductHeaderAccessibilityDA_Factory implements e<AddOnSummaryProductHeaderAccessibilityDA> {

    private static final class InstanceHolder {
        static final AddOnSummaryProductHeaderAccessibilityDA_Factory INSTANCE = new AddOnSummaryProductHeaderAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryProductHeaderAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryProductHeaderAccessibilityDA newInstance() {
        return new AddOnSummaryProductHeaderAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductHeaderAccessibilityDA m285get() {
        return newInstance();
    }
}
