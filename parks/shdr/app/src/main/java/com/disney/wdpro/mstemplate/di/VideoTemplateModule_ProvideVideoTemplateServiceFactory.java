package com.disney.wdpro.mstemplate.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.mstemplate.service.VideoTemplateService;
import com.disney.wdpro.mstemplate.service.VideoTemplateServiceImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class VideoTemplateModule_ProvideVideoTemplateServiceFactory implements Factory {
    private final VideoTemplateModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<VideoTemplateServiceImpl> videoTemplateServiceProvider;

    public VideoTemplateModule_ProvideVideoTemplateServiceFactory(VideoTemplateModule videoTemplateModule, Provider provider, Provider provider2) {
        this.module = videoTemplateModule;
        this.proxyFactoryProvider = provider;
        this.videoTemplateServiceProvider = provider2;
    }

    public static VideoTemplateModule_ProvideVideoTemplateServiceFactory create(VideoTemplateModule videoTemplateModule, Provider provider, Provider provider2) {
        return new VideoTemplateModule_ProvideVideoTemplateServiceFactory(videoTemplateModule, provider, provider2);
    }

    public static VideoTemplateService provideInstance(VideoTemplateModule videoTemplateModule, Provider provider, Provider provider2) {
        return proxyProvideVideoTemplateService(videoTemplateModule, (ProxyFactory) provider.get(), (VideoTemplateServiceImpl) provider2.get());
    }

    public static VideoTemplateService proxyProvideVideoTemplateService(VideoTemplateModule videoTemplateModule, ProxyFactory proxyFactory, VideoTemplateServiceImpl videoTemplateServiceImpl) {
        return (VideoTemplateService) Preconditions.checkNotNull(videoTemplateModule.provideVideoTemplateService(proxyFactory, videoTemplateServiceImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public VideoTemplateService get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.videoTemplateServiceProvider);
    }
}
