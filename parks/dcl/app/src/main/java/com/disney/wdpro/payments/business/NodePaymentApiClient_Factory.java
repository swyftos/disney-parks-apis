package com.disney.wdpro.payments.business;

import com.disney.wdpro.httpclient.HttpApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NodePaymentApiClient_Factory implements Factory<NodePaymentApiClient> {
    private final Provider<String> baseUrlProvider;
    private final Provider<String> baseWalletURLProvider;
    private final Provider<String> clientVersionProvider;
    private final Provider<HttpApiClient> httpApiClientProvider;

    public NodePaymentApiClient_Factory(Provider<HttpApiClient> provider, Provider<String> provider2, Provider<String> provider3, Provider<String> provider4) {
        this.httpApiClientProvider = provider;
        this.baseUrlProvider = provider2;
        this.baseWalletURLProvider = provider3;
        this.clientVersionProvider = provider4;
    }

    @Override // javax.inject.Provider
    public NodePaymentApiClient get() {
        return provideInstance(this.httpApiClientProvider, this.baseUrlProvider, this.baseWalletURLProvider, this.clientVersionProvider);
    }

    public static NodePaymentApiClient provideInstance(Provider<HttpApiClient> provider, Provider<String> provider2, Provider<String> provider3, Provider<String> provider4) {
        return new NodePaymentApiClient(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    public static NodePaymentApiClient_Factory create(Provider<HttpApiClient> provider, Provider<String> provider2, Provider<String> provider3, Provider<String> provider4) {
        return new NodePaymentApiClient_Factory(provider, provider2, provider3, provider4);
    }
}
