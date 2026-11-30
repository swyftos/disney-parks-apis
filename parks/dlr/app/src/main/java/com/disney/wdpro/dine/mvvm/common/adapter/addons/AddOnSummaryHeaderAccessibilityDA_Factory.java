package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryHeaderAccessibilityDA_Factory implements e<AddOnSummaryHeaderAccessibilityDA> {

    private static final class InstanceHolder {
        static final AddOnSummaryHeaderAccessibilityDA_Factory INSTANCE = new AddOnSummaryHeaderAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryHeaderAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryHeaderAccessibilityDA newInstance() {
        return new AddOnSummaryHeaderAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryHeaderAccessibilityDA m223get() {
        return newInstance();
    }
}
