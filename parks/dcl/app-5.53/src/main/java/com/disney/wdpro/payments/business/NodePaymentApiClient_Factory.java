package com.disney.wdpro.payments.business;

import com.disney.wdpro.httpclient.HttpApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NodePaymentApiClient m9827get() {
        return provideInstance(this.httpApiClientProvider, this.baseUrlProvider, this.baseWalletURLProvider, this.clientVersionProvider);
    }

    public static NodePaymentApiClient provideInstance(Provider<HttpApiClient> provider, Provider<String> provider2, Provider<String> provider3, Provider<String> provider4) {
        return new NodePaymentApiClient((HttpApiClient) provider.get(), (String) provider2.get(), (String) provider3.get(), (String) provider4.get());
    }

    public static NodePaymentApiClient_Factory create(Provider<HttpApiClient> provider, Provider<String> provider2, Provider<String> provider3, Provider<String> provider4) {
        return new NodePaymentApiClient_Factory(provider, provider2, provider3, provider4);
    }
}
