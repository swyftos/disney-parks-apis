package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.network.AuthInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<AuthInterceptor> authInterceptorProvider;
    private final PhotoPassModule module;

    public PhotoPassModule_ProvidesOkHttpClientFactory(PhotoPassModule module, Provider<AuthInterceptor> authInterceptorProvider) {
        this.module = module;
        this.authInterceptorProvider = authInterceptorProvider;
    }

    public OkHttpClient get() {
        return providesOkHttpClient(this.module, (AuthInterceptor) this.authInterceptorProvider.get());
    }

    public static PhotoPassModule_ProvidesOkHttpClientFactory create(PhotoPassModule module, Provider<AuthInterceptor> authInterceptorProvider) {
        return new PhotoPassModule_ProvidesOkHttpClientFactory(module, authInterceptorProvider);
    }

    public static OkHttpClient providesOkHttpClient(PhotoPassModule instance, AuthInterceptor authInterceptor) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(instance.providesOkHttpClient(authInterceptor));
    }
}
