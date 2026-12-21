package com.go.disney.disneycruise.di;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.Cache;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideOkHttpCacheFactory implements Factory<Cache> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideOkHttpCacheFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    public Cache get() {
        return provideOkHttpCache(this.module, (Application) this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideOkHttpCacheFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideOkHttpCacheFactory(dclCommonsModule, provider);
    }

    public static Cache provideOkHttpCache(DclCommonsModule dclCommonsModule, Application application) {
        return (Cache) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideOkHttpCache(application));
    }
}
