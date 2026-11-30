package com.disney.wdpro.commercecheckout.ui;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutPaymentMethodsManager_Factory implements e<CheckoutPaymentMethodsManager> {

    private static final class InstanceHolder {
        static final CheckoutPaymentMethodsManager_Factory INSTANCE = new CheckoutPaymentMethodsManager_Factory();

        private InstanceHolder() {
        }
    }

    public static CheckoutPaymentMethodsManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CheckoutPaymentMethodsManager newInstance() {
        return new CheckoutPaymentMethodsManager();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutPaymentMethodsManager m25get() {
        return newInstance();
    }
}
