package com.disney.wdpro.eservices_ui.olci.data;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PaymentManagerImpl_Factory implements e<PaymentManagerImpl> {

    private static final class InstanceHolder {
        static final PaymentManagerImpl_Factory INSTANCE = new PaymentManagerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PaymentManagerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PaymentManagerImpl newInstance() {
        return new PaymentManagerImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentManagerImpl m145get() {
        return newInstance();
    }
}
