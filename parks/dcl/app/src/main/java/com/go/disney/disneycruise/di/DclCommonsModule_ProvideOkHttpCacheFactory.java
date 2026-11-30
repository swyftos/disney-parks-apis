package com.go.disney.disneycruise.di;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.Cache;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideOkHttpCacheFactory implements Factory<Cache> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideOkHttpCacheFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public Cache get() {
        return provideOkHttpCache(this.module, this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideOkHttpCacheFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideOkHttpCacheFactory(dclCommonsModule, provider);
    }

    public static Cache provideOkHttpCache(DclCommonsModule dclCommonsModule, Application application) {
        return (Cache) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideOkHttpCache(application));
    }
}
