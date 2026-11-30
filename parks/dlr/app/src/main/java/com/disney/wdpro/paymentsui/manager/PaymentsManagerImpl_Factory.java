package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.payments.business.PaymentApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentsManagerImpl_Factory implements e<PaymentsManagerImpl> {
    private final j<PaymentApiClient> paymentApiClientProvider;

    private PaymentsManagerImpl_Factory(j<PaymentApiClient> jVar) {
        this.paymentApiClientProvider = jVar;
    }

    public static PaymentsManagerImpl_Factory create(j<PaymentApiClient> jVar) {
        return new PaymentsManagerImpl_Factory(jVar);
    }

    public static PaymentsManagerImpl newInstance(PaymentApiClient paymentApiClient) {
        return new PaymentsManagerImpl(paymentApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentsManagerImpl m23get() {
        return newInstance((PaymentApiClient) this.paymentApiClientProvider.get());
    }
}
