package com.disney.id.android.dagger;

import com.disney.id.android.services.BundlerService;
import javax.inject.Provider;
import jm0.e;
import jm0.i;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes32.dex */
public final class OneIDModule_ProvideBundlerServiceFactory implements e<BundlerService> {
    private final OneIDModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public OneIDModule_ProvideBundlerServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
    }

    public static OneIDModule_ProvideBundlerServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider) {
        return new OneIDModule_ProvideBundlerServiceFactory(oneIDModule, provider);
    }

    public static BundlerService provideBundlerService(OneIDModule oneIDModule, OkHttpClient okHttpClient) {
        return (BundlerService) i.e(oneIDModule.provideBundlerService(okHttpClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BundlerService m33get() {
        return provideBundlerService(this.module, (OkHttpClient) this.okHttpClientProvider.get());
    }
}
