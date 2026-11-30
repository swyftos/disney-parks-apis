package com.disney.wdpro.ma.orion.pam.payments.data.payment;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentMethodRepositoryMock_Factory implements e<OrionPamPaymentMethodRepositoryMock> {

    private static final class InstanceHolder {
        static final OrionPamPaymentMethodRepositoryMock_Factory INSTANCE = new OrionPamPaymentMethodRepositoryMock_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPamPaymentMethodRepositoryMock_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPamPaymentMethodRepositoryMock newInstance() {
        return new OrionPamPaymentMethodRepositoryMock();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentMethodRepositoryMock m126get() {
        return newInstance();
    }
}
