package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.network.DpiMediaService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesDpiMediaServiceClientFactory implements Factory<DpiMediaService> {
    private final Provider<DpiMediaDownloadEnvironment> dpiMediaDownloadEnvironmentProvider;
    private final PhotoPassModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public PhotoPassModule_ProvidesDpiMediaServiceClientFactory(PhotoPassModule module, Provider<DpiMediaDownloadEnvironment> dpiMediaDownloadEnvironmentProvider, Provider<OkHttpClient> okHttpClientProvider) {
        this.module = module;
        this.dpiMediaDownloadEnvironmentProvider = dpiMediaDownloadEnvironmentProvider;
        this.okHttpClientProvider = okHttpClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DpiMediaService m9952get() {
        return providesDpiMediaServiceClient(this.module, (DpiMediaDownloadEnvironment) this.dpiMediaDownloadEnvironmentProvider.get(), (OkHttpClient) this.okHttpClientProvider.get());
    }

    public static PhotoPassModule_ProvidesDpiMediaServiceClientFactory create(PhotoPassModule module, Provider<DpiMediaDownloadEnvironment> dpiMediaDownloadEnvironmentProvider, Provider<OkHttpClient> okHttpClientProvider) {
        return new PhotoPassModule_ProvidesDpiMediaServiceClientFactory(module, dpiMediaDownloadEnvironmentProvider, okHttpClientProvider);
    }

    public static DpiMediaService providesDpiMediaServiceClient(PhotoPassModule instance, DpiMediaDownloadEnvironment dpiMediaDownloadEnvironment, OkHttpClient okHttpClient) {
        return (DpiMediaService) Preconditions.checkNotNullFromProvides(instance.providesDpiMediaServiceClient(dpiMediaDownloadEnvironment, okHttpClient));
    }
}
