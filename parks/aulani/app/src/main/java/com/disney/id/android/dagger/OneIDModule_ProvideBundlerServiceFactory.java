package com.disney.id.android.dagger;

import com.disney.id.android.services.BundlerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideBundlerServiceFactory implements Factory<BundlerService> {
    private final OneIDModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public OneIDModule_ProvideBundlerServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BundlerService m315get() {
        return provideBundlerService(this.module, (OkHttpClient) this.okHttpClientProvider.get());
    }

    public static OneIDModule_ProvideBundlerServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider) {
        return new OneIDModule_ProvideBundlerServiceFactory(oneIDModule, provider);
    }

    public static BundlerService provideBundlerService(OneIDModule oneIDModule, OkHttpClient okHttpClient) {
        return (BundlerService) Preconditions.checkNotNullFromProvides(oneIDModule.provideBundlerService(okHttpClient));
    }
}
