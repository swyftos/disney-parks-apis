package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class TotalPaymentAccessibilityDA_Factory implements e<TotalPaymentAccessibilityDA> {

    private static final class InstanceHolder {
        static final TotalPaymentAccessibilityDA_Factory INSTANCE = new TotalPaymentAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static TotalPaymentAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TotalPaymentAccessibilityDA newInstance() {
        return new TotalPaymentAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TotalPaymentAccessibilityDA m215get() {
        return newInstance();
    }
}
