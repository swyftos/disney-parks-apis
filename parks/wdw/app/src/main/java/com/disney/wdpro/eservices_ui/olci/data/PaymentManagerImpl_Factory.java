package com.disney.wdpro.eservices_ui.olci.data;

import jm0.e;

/* JADX INFO: loaded from: classes3.dex */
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
    public PaymentManagerImpl m47get() {
        return newInstance();
    }
}
