package com.disney.id.android.dagger;

import com.disney.id.android.ConfigHandler;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.GCService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class OneIDModule_ProvideGCServiceFactory implements Factory<GCService> {
    private final Provider baseUrlProvider;
    private final Provider configHandlerProvider;
    private final Provider loggerProvider;
    private final OneIDModule module;
    private final Provider okHttpClientProvider;

    public OneIDModule_ProvideGCServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<ConfigHandler> provider2, Provider<String> provider3, Provider<Logger> provider4) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
        this.configHandlerProvider = provider2;
        this.baseUrlProvider = provider3;
        this.loggerProvider = provider4;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GCService m1122get() {
        return provideGCService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (ConfigHandler) this.configHandlerProvider.get(), (String) this.baseUrlProvider.get(), (Logger) this.loggerProvider.get());
    }

    public static OneIDModule_ProvideGCServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<ConfigHandler> provider2, Provider<String> provider3, Provider<Logger> provider4) {
        return new OneIDModule_ProvideGCServiceFactory(oneIDModule, provider, provider2, provider3, provider4);
    }

    public static GCService provideGCService(OneIDModule oneIDModule, OkHttpClient okHttpClient, ConfigHandler configHandler, String str, Logger logger) {
        return (GCService) Preconditions.checkNotNullFromProvides(oneIDModule.provideGCService(okHttpClient, configHandler, str, logger));
    }
}
