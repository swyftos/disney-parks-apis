package com.disney.wdpro.park;

import com.disney.wdpro.facilityui.manager.PathDistanceManager;
import com.disney.wdpro.facilityui.manager.PathDistanceManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidePathDistanceManagerFactory implements Factory {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<PathDistanceManagerImpl> managerProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvidePathDistanceManagerFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<PathDistanceManagerImpl> provider2) {
        this.module = parkLibModule;
        this.factoryProvider = provider;
        this.managerProvider = provider2;
    }

    public static ParkLibModule_ProvidePathDistanceManagerFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<PathDistanceManagerImpl> provider2) {
        return new ParkLibModule_ProvidePathDistanceManagerFactory(parkLibModule, provider, provider2);
    }

    public static PathDistanceManager provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<PathDistanceManagerImpl> provider2) {
        return proxyProvidePathDistanceManager(parkLibModule, provider.get(), provider2.get());
    }

    public static PathDistanceManager proxyProvidePathDistanceManager(ParkLibModule parkLibModule, ProxyFactory proxyFactory, PathDistanceManagerImpl pathDistanceManagerImpl) {
        return (PathDistanceManager) Preconditions.checkNotNull(parkLibModule.providePathDistanceManager(proxyFactory, pathDistanceManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public PathDistanceManager get() {
        return provideInstance(this.module, this.factoryProvider, this.managerProvider);
    }
}
