package com.go.disney.disneycruise.paymentmethod;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsEnvironment_Factory implements Factory<DclCommonsEnvironment> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private DclCommonsEnvironment_Factory(Provider<ParkAppConfiguration> provider, Provider<ResourceProvider> provider2) {
        this.parkAppConfigurationProvider = provider;
        this.resourceProvider = provider2;
    }

    @Override // javax.inject.Provider
    public DclCommonsEnvironment get() {
        return newInstance(this.parkAppConfigurationProvider.get(), this.resourceProvider.get());
    }

    public static DclCommonsEnvironment_Factory create(Provider<ParkAppConfiguration> provider, Provider<ResourceProvider> provider2) {
        return new DclCommonsEnvironment_Factory(provider, provider2);
    }

    public static DclCommonsEnvironment newInstance(ParkAppConfiguration parkAppConfiguration, ResourceProvider resourceProvider) {
        return new DclCommonsEnvironment(parkAppConfiguration, resourceProvider);
    }
}
