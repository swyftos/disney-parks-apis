package com.go.disney.disneycruise.di;

import android.app.Application;
import android.net.ConnectivityManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideConnectivityManagerFactory implements Factory<ConnectivityManager> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideConnectivityManagerFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConnectivityManager m1063get() {
        return provideConnectivityManager(this.module, (Application) this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideConnectivityManagerFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideConnectivityManagerFactory(dclCommonsModule, provider);
    }

    public static ConnectivityManager provideConnectivityManager(DclCommonsModule dclCommonsModule, Application application) {
        return (ConnectivityManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideConnectivityManager(application));
    }
}
