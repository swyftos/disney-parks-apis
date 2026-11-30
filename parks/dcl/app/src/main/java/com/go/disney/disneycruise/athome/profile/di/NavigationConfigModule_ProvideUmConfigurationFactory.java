package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.um.UmEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideUmConfigurationFactory implements Factory<UmConfiguration> {
    private final Provider<Context> contextProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<UmEnvironment> umEnvironmentProvider;

    private NavigationConfigModule_ProvideUmConfigurationFactory(Provider<UmEnvironment> umEnvironmentProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.umEnvironmentProvider = umEnvironmentProvider;
        this.contextProvider = contextProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public UmConfiguration get() {
        return provideUmConfiguration(this.umEnvironmentProvider.get(), this.contextProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static NavigationConfigModule_ProvideUmConfigurationFactory create(Provider<UmEnvironment> umEnvironmentProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new NavigationConfigModule_ProvideUmConfigurationFactory(umEnvironmentProvider, contextProvider, parkAppConfigurationProvider);
    }

    public static UmConfiguration provideUmConfiguration(UmEnvironment umEnvironment, Context context, ParkAppConfiguration parkAppConfiguration) {
        return (UmConfiguration) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideUmConfiguration(umEnvironment, context, parkAppConfiguration));
    }
}
