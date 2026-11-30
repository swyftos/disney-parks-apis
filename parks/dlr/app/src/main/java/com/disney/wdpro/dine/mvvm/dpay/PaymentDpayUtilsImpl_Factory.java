package com.disney.wdpro.dine.mvvm.dpay;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class PaymentDpayUtilsImpl_Factory implements e<PaymentDpayUtilsImpl> {

    private static final class InstanceHolder {
        static final PaymentDpayUtilsImpl_Factory INSTANCE = new PaymentDpayUtilsImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PaymentDpayUtilsImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PaymentDpayUtilsImpl newInstance() {
        return new PaymentDpayUtilsImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentDpayUtilsImpl m286get() {
        return newInstance();
    }
}
