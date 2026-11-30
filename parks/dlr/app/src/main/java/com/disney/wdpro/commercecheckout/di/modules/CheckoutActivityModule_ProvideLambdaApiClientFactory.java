package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.managers.LambdaApiClient;
import com.disney.wdpro.commercecheckout.ui.managers.LambdaApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideLambdaApiClientFactory implements e<LambdaApiClient> {
    private final j<LambdaApiClientImpl> lambdaApiClientProvider;
    private final CheckoutActivityModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CheckoutActivityModule_ProvideLambdaApiClientFactory(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<LambdaApiClientImpl> jVar2) {
        this.module = checkoutActivityModule;
        this.proxyFactoryProvider = jVar;
        this.lambdaApiClientProvider = jVar2;
    }

    public static CheckoutActivityModule_ProvideLambdaApiClientFactory create(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<LambdaApiClientImpl> jVar2) {
        return new CheckoutActivityModule_ProvideLambdaApiClientFactory(checkoutActivityModule, jVar, jVar2);
    }

    public static LambdaApiClient provideLambdaApiClient(CheckoutActivityModule checkoutActivityModule, ProxyFactory proxyFactory, LambdaApiClientImpl lambdaApiClientImpl) {
        return (LambdaApiClient) i.e(checkoutActivityModule.provideLambdaApiClient(proxyFactory, lambdaApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LambdaApiClient m16get() {
        return provideLambdaApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (LambdaApiClientImpl) this.lambdaApiClientProvider.get());
    }
}
