package com.disney.wdpro.photopassdownloads.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesMediaDownloadClientFactory implements Factory<OkHttpClient> {
    private final PhotoPassModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public PhotoPassModule_ProvidesMediaDownloadClientFactory(PhotoPassModule module, Provider<OkHttpClient> okHttpClientProvider) {
        this.module = module;
        this.okHttpClientProvider = okHttpClientProvider;
    }

    public OkHttpClient get() {
        return providesMediaDownloadClient(this.module, (OkHttpClient) this.okHttpClientProvider.get());
    }

    public static PhotoPassModule_ProvidesMediaDownloadClientFactory create(PhotoPassModule module, Provider<OkHttpClient> okHttpClientProvider) {
        return new PhotoPassModule_ProvidesMediaDownloadClientFactory(module, okHttpClientProvider);
    }

    public static OkHttpClient providesMediaDownloadClient(PhotoPassModule instance, OkHttpClient okHttpClient) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(instance.providesMediaDownloadClient(okHttpClient));
    }
}
