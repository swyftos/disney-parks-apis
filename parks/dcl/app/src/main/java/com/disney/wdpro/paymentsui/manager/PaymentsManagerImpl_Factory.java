package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.payments.business.PaymentApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentsManagerImpl_Factory implements Factory<PaymentsManagerImpl> {
    private final Provider<PaymentApiClient> paymentApiClientProvider;

    public PaymentsManagerImpl_Factory(Provider<PaymentApiClient> provider) {
        this.paymentApiClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentsManagerImpl m9906get() {
        return provideInstance(this.paymentApiClientProvider);
    }

    public static PaymentsManagerImpl provideInstance(Provider<PaymentApiClient> provider) {
        return new PaymentsManagerImpl((PaymentApiClient) provider.get());
    }

    public static PaymentsManagerImpl_Factory create(Provider<PaymentApiClient> provider) {
        return new PaymentsManagerImpl_Factory(provider);
    }
}
