package com.disney.wdpro.ma.orion.pam.payments.data.payment;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentMethodRepositoryImpl_Factory implements e<OrionPamPaymentMethodRepositoryImpl> {

    private static final class InstanceHolder {
        static final OrionPamPaymentMethodRepositoryImpl_Factory INSTANCE = new OrionPamPaymentMethodRepositoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPamPaymentMethodRepositoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPamPaymentMethodRepositoryImpl newInstance() {
        return new OrionPamPaymentMethodRepositoryImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentMethodRepositoryImpl m125get() {
        return newInstance();
    }
}
