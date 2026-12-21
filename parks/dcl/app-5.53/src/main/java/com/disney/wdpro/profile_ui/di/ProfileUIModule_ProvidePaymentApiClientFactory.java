package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.PaymentApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvidePaymentApiClientFactory implements Factory<PaymentApiClient> {
    private final ProfileUIModule module;
    private final Provider<PaymentApiClientImpl> paymentApiClientProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ProfileUIModule_ProvidePaymentApiClientFactory(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<PaymentApiClientImpl> provider2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = provider;
        this.paymentApiClientProvider = provider2;
    }

    @Override // javax.inject.Provider
    public PaymentApiClient get() {
        return providePaymentApiClient(this.module, this.proxyFactoryProvider.get(), this.paymentApiClientProvider.get());
    }

    public static ProfileUIModule_ProvidePaymentApiClientFactory create(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<PaymentApiClientImpl> provider2) {
        return new ProfileUIModule_ProvidePaymentApiClientFactory(profileUIModule, provider, provider2);
    }

    public static PaymentApiClient providePaymentApiClient(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, PaymentApiClientImpl paymentApiClientImpl) {
        return (PaymentApiClient) Preconditions.checkNotNullFromProvides(profileUIModule.providePaymentApiClient(proxyFactory, paymentApiClientImpl));
    }
}
