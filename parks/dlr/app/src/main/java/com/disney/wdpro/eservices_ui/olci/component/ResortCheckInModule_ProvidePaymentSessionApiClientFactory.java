package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidePaymentSessionApiClientFactory implements e<PaymentSessionApiClient> {
    private final ResortCheckInModule module;
    private final j<PaymentSessionApiClientImpl> paymentSessionApiClientProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortCheckInModule_ProvidePaymentSessionApiClientFactory(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<PaymentSessionApiClientImpl> jVar2) {
        this.module = resortCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.paymentSessionApiClientProvider = jVar2;
    }

    public static ResortCheckInModule_ProvidePaymentSessionApiClientFactory create(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<PaymentSessionApiClientImpl> jVar2) {
        return new ResortCheckInModule_ProvidePaymentSessionApiClientFactory(resortCheckInModule, jVar, jVar2);
    }

    public static PaymentSessionApiClient providePaymentSessionApiClient(ResortCheckInModule resortCheckInModule, ProxyFactory proxyFactory, PaymentSessionApiClientImpl paymentSessionApiClientImpl) {
        return (PaymentSessionApiClient) i.e(resortCheckInModule.providePaymentSessionApiClient(proxyFactory, paymentSessionApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionApiClient m117get() {
        return providePaymentSessionApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PaymentSessionApiClientImpl) this.paymentSessionApiClientProvider.get());
    }
}
