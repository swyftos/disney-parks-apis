package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClient;
import com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCheckoutApiClientFactory implements e<CheckoutApiClient> {
    private final j<CheckoutApiClientImpl> checkoutApiClientProvider;
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDetailModule_ProvideCheckoutApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<CheckoutApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.checkoutApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideCheckoutApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<CheckoutApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideCheckoutApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static CheckoutApiClient provideCheckoutApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, CheckoutApiClientImpl checkoutApiClientImpl) {
        return (CheckoutApiClient) i.e(resortDetailModule.provideCheckoutApiClient(proxyFactory, checkoutApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutApiClient m281get() {
        return provideCheckoutApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CheckoutApiClientImpl) this.checkoutApiClientProvider.get());
    }
}
