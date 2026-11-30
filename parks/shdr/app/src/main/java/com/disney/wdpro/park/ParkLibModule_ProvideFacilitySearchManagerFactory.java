package com.disney.wdpro.park;

import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.manager.FacilitySearchManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideFacilitySearchManagerFactory implements Factory {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<FacilitySearchManagerImpl> managerProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideFacilitySearchManagerFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FacilitySearchManagerImpl> provider2) {
        this.module = parkLibModule;
        this.factoryProvider = provider;
        this.managerProvider = provider2;
    }

    public static ParkLibModule_ProvideFacilitySearchManagerFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FacilitySearchManagerImpl> provider2) {
        return new ParkLibModule_ProvideFacilitySearchManagerFactory(parkLibModule, provider, provider2);
    }

    public static FacilitySearchManager provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FacilitySearchManagerImpl> provider2) {
        return proxyProvideFacilitySearchManager(parkLibModule, provider.get(), provider2.get());
    }

    public static FacilitySearchManager proxyProvideFacilitySearchManager(ParkLibModule parkLibModule, ProxyFactory proxyFactory, FacilitySearchManagerImpl facilitySearchManagerImpl) {
        return (FacilitySearchManager) Preconditions.checkNotNull(parkLibModule.provideFacilitySearchManager(proxyFactory, facilitySearchManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FacilitySearchManager get() {
        return provideInstance(this.module, this.factoryProvider, this.managerProvider);
    }
}
