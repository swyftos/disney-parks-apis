package com.go.disney.disneycruise.di;

import android.app.Application;
import android.net.ConnectivityManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideConnectivityManagerFactory implements Factory<ConnectivityManager> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideConnectivityManagerFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public ConnectivityManager get() {
        return provideConnectivityManager(this.module, this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideConnectivityManagerFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideConnectivityManagerFactory(dclCommonsModule, provider);
    }

    public static ConnectivityManager provideConnectivityManager(DclCommonsModule dclCommonsModule, Application application) {
        return (ConnectivityManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideConnectivityManager(application));
    }
}
