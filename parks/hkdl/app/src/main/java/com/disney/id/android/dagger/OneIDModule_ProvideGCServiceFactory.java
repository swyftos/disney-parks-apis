package com.disney.id.android.dagger;

import com.disney.id.android.ConfigHandler;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.GCService;
import dl0.e;
import dl0.i;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideGCServiceFactory implements e<GCService> {
    private final Provider<String> baseUrlProvider;
    private final Provider<ConfigHandler> configHandlerProvider;
    private final Provider<Logger> loggerProvider;
    private final OneIDModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public OneIDModule_ProvideGCServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<ConfigHandler> provider2, Provider<String> provider3, Provider<Logger> provider4) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
        this.configHandlerProvider = provider2;
        this.baseUrlProvider = provider3;
        this.loggerProvider = provider4;
    }

    public static OneIDModule_ProvideGCServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<ConfigHandler> provider2, Provider<String> provider3, Provider<Logger> provider4) {
        return new OneIDModule_ProvideGCServiceFactory(oneIDModule, provider, provider2, provider3, provider4);
    }

    public static GCService provideGCService(OneIDModule oneIDModule, OkHttpClient okHttpClient, ConfigHandler configHandler, String str, Logger logger) {
        return (GCService) i.e(oneIDModule.provideGCService(okHttpClient, configHandler, str, logger));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GCService m146get() {
        return provideGCService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (ConfigHandler) this.configHandlerProvider.get(), (String) this.baseUrlProvider.get(), (Logger) this.loggerProvider.get());
    }
}
