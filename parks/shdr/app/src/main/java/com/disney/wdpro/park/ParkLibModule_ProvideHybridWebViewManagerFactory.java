package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.park.manager.MyCenterUserInfoManager;
import com.disney.wdpro.park.manager.MyCenterUserInfoManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideHybridWebViewManagerFactory implements Factory {
    private final ParkLibModule module;
    private final Provider<MyCenterUserInfoManagerImpl> myCenterUserInfoManagerProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ParkLibModule_ProvideHybridWebViewManagerFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<MyCenterUserInfoManagerImpl> provider2) {
        this.module = parkLibModule;
        this.proxyFactoryProvider = provider;
        this.myCenterUserInfoManagerProvider = provider2;
    }

    public static ParkLibModule_ProvideHybridWebViewManagerFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<MyCenterUserInfoManagerImpl> provider2) {
        return new ParkLibModule_ProvideHybridWebViewManagerFactory(parkLibModule, provider, provider2);
    }

    public static MyCenterUserInfoManager provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<MyCenterUserInfoManagerImpl> provider2) {
        return proxyProvideHybridWebViewManager(parkLibModule, provider.get(), provider2.get());
    }

    public static MyCenterUserInfoManager proxyProvideHybridWebViewManager(ParkLibModule parkLibModule, ProxyFactory proxyFactory, MyCenterUserInfoManagerImpl myCenterUserInfoManagerImpl) {
        return (MyCenterUserInfoManager) Preconditions.checkNotNull(parkLibModule.provideHybridWebViewManager(proxyFactory, myCenterUserInfoManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyCenterUserInfoManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.myCenterUserInfoManagerProvider);
    }
}
