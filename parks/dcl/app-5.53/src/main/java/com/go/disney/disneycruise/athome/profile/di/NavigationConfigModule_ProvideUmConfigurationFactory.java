package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.um.UmEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideUmConfigurationFactory implements Factory<UmConfiguration> {
    private final Provider<Context> contextProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<UmEnvironment> umEnvironmentProvider;

    private NavigationConfigModule_ProvideUmConfigurationFactory(Provider<UmEnvironment> umEnvironmentProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.umEnvironmentProvider = umEnvironmentProvider;
        this.contextProvider = contextProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UmConfiguration m460get() {
        return provideUmConfiguration((UmEnvironment) this.umEnvironmentProvider.get(), (Context) this.contextProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static NavigationConfigModule_ProvideUmConfigurationFactory create(Provider<UmEnvironment> umEnvironmentProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new NavigationConfigModule_ProvideUmConfigurationFactory(umEnvironmentProvider, contextProvider, parkAppConfigurationProvider);
    }

    public static UmConfiguration provideUmConfiguration(UmEnvironment umEnvironment, Context context, ParkAppConfiguration parkAppConfiguration) {
        return (UmConfiguration) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideUmConfiguration(umEnvironment, context, parkAppConfiguration));
    }
}
