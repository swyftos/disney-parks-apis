package com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PaymentSessionLocalDataSourceImpl_Factory implements e<PaymentSessionLocalDataSourceImpl> {

    private static final class InstanceHolder {
        static final PaymentSessionLocalDataSourceImpl_Factory INSTANCE = new PaymentSessionLocalDataSourceImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PaymentSessionLocalDataSourceImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PaymentSessionLocalDataSourceImpl newInstance() {
        return new PaymentSessionLocalDataSourceImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionLocalDataSourceImpl m149get() {
        return newInstance();
    }
}
