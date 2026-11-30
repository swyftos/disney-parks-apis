package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.payments.business.PaymentApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class PaymentsManagerImpl_Factory implements Factory<PaymentsManagerImpl> {
    private final Provider<PaymentApiClient> paymentApiClientProvider;

    public PaymentsManagerImpl_Factory(Provider<PaymentApiClient> provider) {
        this.paymentApiClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public PaymentsManagerImpl get() {
        return provideInstance(this.paymentApiClientProvider);
    }

    public static PaymentsManagerImpl provideInstance(Provider<PaymentApiClient> provider) {
        return new PaymentsManagerImpl(provider.get());
    }

    public static PaymentsManagerImpl_Factory create(Provider<PaymentApiClient> provider) {
        return new PaymentsManagerImpl_Factory(provider);
    }
}
