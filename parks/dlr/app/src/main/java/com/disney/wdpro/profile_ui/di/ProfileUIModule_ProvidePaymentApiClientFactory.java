package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.PaymentApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvidePaymentApiClientFactory implements e<PaymentApiClient> {
    private final ProfileUIModule module;
    private final j<PaymentApiClientImpl> paymentApiClientProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvidePaymentApiClientFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<PaymentApiClientImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.paymentApiClientProvider = jVar2;
    }

    public static ProfileUIModule_ProvidePaymentApiClientFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<PaymentApiClientImpl> jVar2) {
        return new ProfileUIModule_ProvidePaymentApiClientFactory(profileUIModule, jVar, jVar2);
    }

    public static PaymentApiClient providePaymentApiClient(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, PaymentApiClientImpl paymentApiClientImpl) {
        return (PaymentApiClient) i.e(profileUIModule.providePaymentApiClient(proxyFactory, paymentApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentApiClient m513get() {
        return providePaymentApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PaymentApiClientImpl) this.paymentApiClientProvider.get());
    }
}
