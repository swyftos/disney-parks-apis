package com.disney.wdpro.park;

import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidesFacilityNavigationManagerFactory implements Factory {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<FacilityNavigationManagerImpl> managerProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvidesFacilityNavigationManagerFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FacilityNavigationManagerImpl> provider2) {
        this.module = parkLibModule;
        this.factoryProvider = provider;
        this.managerProvider = provider2;
    }

    public static ParkLibModule_ProvidesFacilityNavigationManagerFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FacilityNavigationManagerImpl> provider2) {
        return new ParkLibModule_ProvidesFacilityNavigationManagerFactory(parkLibModule, provider, provider2);
    }

    public static FacilityNavigationManager provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FacilityNavigationManagerImpl> provider2) {
        return proxyProvidesFacilityNavigationManager(parkLibModule, provider.get(), provider2.get());
    }

    public static FacilityNavigationManager proxyProvidesFacilityNavigationManager(ParkLibModule parkLibModule, ProxyFactory proxyFactory, FacilityNavigationManagerImpl facilityNavigationManagerImpl) {
        return (FacilityNavigationManager) Preconditions.checkNotNull(parkLibModule.providesFacilityNavigationManager(proxyFactory, facilityNavigationManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FacilityNavigationManager get() {
        return provideInstance(this.module, this.factoryProvider, this.managerProvider);
    }
}
