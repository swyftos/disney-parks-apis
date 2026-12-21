package com.go.disney.disneycruise.di;

import android.app.Application;
import android.net.wifi.WifiManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideWifiManagerFactory implements Factory<WifiManager> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideWifiManagerFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WifiManager m1092get() {
        return provideWifiManager(this.module, (Application) this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideWifiManagerFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideWifiManagerFactory(dclCommonsModule, provider);
    }

    public static WifiManager provideWifiManager(DclCommonsModule dclCommonsModule, Application application) {
        return (WifiManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideWifiManager(application));
    }
}
