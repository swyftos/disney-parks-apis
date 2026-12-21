package com.disney.wdpro.photopassdownloads.data;

import android.content.Context;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import dagger.internal.Factory;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MediaRepository_Factory implements Factory<MediaRepository> {
    private final Provider<Context> contextProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public MediaRepository_Factory(Provider<Context> contextProvider, Provider<OkHttpClient> okHttpClientProvider, Provider<Logger> loggerProvider) {
        this.contextProvider = contextProvider;
        this.okHttpClientProvider = okHttpClientProvider;
        this.loggerProvider = loggerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MediaRepository m9932get() {
        return newInstance((Context) this.contextProvider.get(), (OkHttpClient) this.okHttpClientProvider.get(), (Logger) this.loggerProvider.get());
    }

    public static MediaRepository_Factory create(Provider<Context> contextProvider, Provider<OkHttpClient> okHttpClientProvider, Provider<Logger> loggerProvider) {
        return new MediaRepository_Factory(contextProvider, okHttpClientProvider, loggerProvider);
    }

    public static MediaRepository newInstance(Context context, OkHttpClient okHttpClient, Logger logger) {
        return new MediaRepository(context, okHttpClient, logger);
    }
}
