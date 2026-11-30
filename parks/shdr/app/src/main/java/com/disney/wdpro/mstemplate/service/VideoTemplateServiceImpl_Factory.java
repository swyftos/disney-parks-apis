package com.disney.wdpro.mstemplate.service;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.mstemplate.di.VideoTemplateEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class VideoTemplateServiceImpl_Factory implements Factory {
    private final Provider<VideoTemplateEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public VideoTemplateServiceImpl_Factory(Provider provider, Provider provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static VideoTemplateServiceImpl_Factory create(Provider provider, Provider provider2) {
        return new VideoTemplateServiceImpl_Factory(provider, provider2);
    }

    public static VideoTemplateServiceImpl provideInstance(Provider provider, Provider provider2) {
        return new VideoTemplateServiceImpl((OAuthApiClient) provider.get(), (VideoTemplateEnvironment) provider2.get());
    }

    @Override // javax.inject.Provider
    public VideoTemplateServiceImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
