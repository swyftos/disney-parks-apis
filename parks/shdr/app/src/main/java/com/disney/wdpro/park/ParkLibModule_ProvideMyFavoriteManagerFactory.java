package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.park.manager.MyFavoriteManager;
import com.disney.wdpro.park.manager.MyFavoriteManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideMyFavoriteManagerFactory implements Factory {
    private final ParkLibModule module;
    private final Provider<MyFavoriteManagerImpl> myFavoriteManagerProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ParkLibModule_ProvideMyFavoriteManagerFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<MyFavoriteManagerImpl> provider2) {
        this.module = parkLibModule;
        this.proxyFactoryProvider = provider;
        this.myFavoriteManagerProvider = provider2;
    }

    public static ParkLibModule_ProvideMyFavoriteManagerFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<MyFavoriteManagerImpl> provider2) {
        return new ParkLibModule_ProvideMyFavoriteManagerFactory(parkLibModule, provider, provider2);
    }

    public static MyFavoriteManager provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<MyFavoriteManagerImpl> provider2) {
        return proxyProvideMyFavoriteManager(parkLibModule, provider.get(), provider2.get());
    }

    public static MyFavoriteManager proxyProvideMyFavoriteManager(ParkLibModule parkLibModule, ProxyFactory proxyFactory, MyFavoriteManagerImpl myFavoriteManagerImpl) {
        return (MyFavoriteManager) Preconditions.checkNotNull(parkLibModule.provideMyFavoriteManager(proxyFactory, myFavoriteManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyFavoriteManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.myFavoriteManagerProvider);
    }
}
