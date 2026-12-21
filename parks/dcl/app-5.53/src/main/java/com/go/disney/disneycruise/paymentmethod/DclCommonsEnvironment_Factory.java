package com.go.disney.disneycruise.paymentmethod;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsEnvironment_Factory implements Factory<DclCommonsEnvironment> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private DclCommonsEnvironment_Factory(Provider<ParkAppConfiguration> provider, Provider<ResourceProvider> provider2) {
        this.parkAppConfigurationProvider = provider;
        this.resourceProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclCommonsEnvironment m1653get() {
        return newInstance((ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ResourceProvider) this.resourceProvider.get());
    }

    public static DclCommonsEnvironment_Factory create(Provider<ParkAppConfiguration> provider, Provider<ResourceProvider> provider2) {
        return new DclCommonsEnvironment_Factory(provider, provider2);
    }

    public static DclCommonsEnvironment newInstance(ParkAppConfiguration parkAppConfiguration, ResourceProvider resourceProvider) {
        return new DclCommonsEnvironment(parkAppConfiguration, resourceProvider);
    }
}
