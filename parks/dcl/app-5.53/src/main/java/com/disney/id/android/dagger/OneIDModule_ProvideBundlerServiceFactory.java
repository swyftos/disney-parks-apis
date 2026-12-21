package com.disney.id.android.dagger;

import com.disney.id.android.services.BundlerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDModule_ProvideBundlerServiceFactory implements Factory<BundlerService> {
    private final OneIDModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public OneIDModule_ProvideBundlerServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public BundlerService get() {
        return provideBundlerService(this.module, this.okHttpClientProvider.get());
    }

    public static OneIDModule_ProvideBundlerServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider) {
        return new OneIDModule_ProvideBundlerServiceFactory(oneIDModule, provider);
    }

    public static BundlerService provideBundlerService(OneIDModule oneIDModule, OkHttpClient okHttpClient) {
        return (BundlerService) Preconditions.checkNotNullFromProvides(oneIDModule.provideBundlerService(okHttpClient));
    }
}
