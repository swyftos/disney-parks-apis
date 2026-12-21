package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class VmmsApiClientImpl_Factory implements Factory<VmmsApiClientImpl> {
    private final Provider<HttpApiClient> httpApiClientProvider;
    private final Provider<UrlBuilder> urlBuilderProvider;
    private final Provider<MbleUserInfo> userInfoProvider;

    private VmmsApiClientImpl_Factory(Provider<UrlBuilder> urlBuilderProvider, Provider<HttpApiClient> httpApiClientProvider, Provider<MbleUserInfo> userInfoProvider) {
        this.urlBuilderProvider = urlBuilderProvider;
        this.httpApiClientProvider = httpApiClientProvider;
        this.userInfoProvider = userInfoProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsApiClientImpl m9792get() {
        return newInstance((UrlBuilder) this.urlBuilderProvider.get(), (HttpApiClient) this.httpApiClientProvider.get(), (MbleUserInfo) this.userInfoProvider.get());
    }

    public static VmmsApiClientImpl_Factory create(Provider<UrlBuilder> urlBuilderProvider, Provider<HttpApiClient> httpApiClientProvider, Provider<MbleUserInfo> userInfoProvider) {
        return new VmmsApiClientImpl_Factory(urlBuilderProvider, httpApiClientProvider, userInfoProvider);
    }

    public static VmmsApiClientImpl newInstance(UrlBuilder urlBuilder, HttpApiClient httpApiClient, MbleUserInfo userInfo) {
        return new VmmsApiClientImpl(urlBuilder, httpApiClient, userInfo);
    }
}
