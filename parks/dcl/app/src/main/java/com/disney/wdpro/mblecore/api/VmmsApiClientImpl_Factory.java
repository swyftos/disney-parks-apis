package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class VmmsApiClientImpl_Factory implements Factory<VmmsApiClientImpl> {
    private final Provider<HttpApiClient> httpApiClientProvider;
    private final Provider<UrlBuilder> urlBuilderProvider;
    private final Provider<MbleUserInfo> userInfoProvider;

    private VmmsApiClientImpl_Factory(Provider<UrlBuilder> urlBuilderProvider, Provider<HttpApiClient> httpApiClientProvider, Provider<MbleUserInfo> userInfoProvider) {
        this.urlBuilderProvider = urlBuilderProvider;
        this.httpApiClientProvider = httpApiClientProvider;
        this.userInfoProvider = userInfoProvider;
    }

    @Override // javax.inject.Provider
    public VmmsApiClientImpl get() {
        return newInstance(this.urlBuilderProvider.get(), this.httpApiClientProvider.get(), this.userInfoProvider.get());
    }

    public static VmmsApiClientImpl_Factory create(Provider<UrlBuilder> urlBuilderProvider, Provider<HttpApiClient> httpApiClientProvider, Provider<MbleUserInfo> userInfoProvider) {
        return new VmmsApiClientImpl_Factory(urlBuilderProvider, httpApiClientProvider, userInfoProvider);
    }

    public static VmmsApiClientImpl newInstance(UrlBuilder urlBuilder, HttpApiClient httpApiClient, MbleUserInfo userInfo) {
        return new VmmsApiClientImpl(urlBuilder, httpApiClient, userInfo);
    }
}
