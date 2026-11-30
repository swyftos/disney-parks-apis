package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CreditCardAccessibilityDA_Factory implements e<CreditCardAccessibilityDA> {

    private static final class InstanceHolder {
        static final CreditCardAccessibilityDA_Factory INSTANCE = new CreditCardAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static CreditCardAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreditCardAccessibilityDA newInstance() {
        return new CreditCardAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreditCardAccessibilityDA m231get() {
        return newInstance();
    }
}
