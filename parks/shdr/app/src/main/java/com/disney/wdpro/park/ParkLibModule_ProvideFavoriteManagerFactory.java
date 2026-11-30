package com.disney.wdpro.park;

import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.manager.FavoriteManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideFavoriteManagerFactory implements Factory {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<FavoriteManagerImpl> managerProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideFavoriteManagerFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FavoriteManagerImpl> provider2) {
        this.module = parkLibModule;
        this.factoryProvider = provider;
        this.managerProvider = provider2;
    }

    public static ParkLibModule_ProvideFavoriteManagerFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FavoriteManagerImpl> provider2) {
        return new ParkLibModule_ProvideFavoriteManagerFactory(parkLibModule, provider, provider2);
    }

    public static FavoriteManager provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<FavoriteManagerImpl> provider2) {
        return proxyProvideFavoriteManager(parkLibModule, provider.get(), provider2.get());
    }

    public static FavoriteManager proxyProvideFavoriteManager(ParkLibModule parkLibModule, ProxyFactory proxyFactory, FavoriteManagerImpl favoriteManagerImpl) {
        return (FavoriteManager) Preconditions.checkNotNull(parkLibModule.provideFavoriteManager(proxyFactory, favoriteManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FavoriteManager get() {
        return provideInstance(this.module, this.factoryProvider, this.managerProvider);
    }
}
