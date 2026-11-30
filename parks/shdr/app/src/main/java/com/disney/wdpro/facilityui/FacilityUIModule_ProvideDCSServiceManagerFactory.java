package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager;
import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideDCSServiceManagerFactory implements Factory {
    private final Provider<DCSServiceManagerImpl> dcsServiceManagerImplProvider;
    private final FacilityUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public FacilityUIModule_ProvideDCSServiceManagerFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<DCSServiceManagerImpl> provider2) {
        this.module = facilityUIModule;
        this.proxyFactoryProvider = provider;
        this.dcsServiceManagerImplProvider = provider2;
    }

    public static FacilityUIModule_ProvideDCSServiceManagerFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<DCSServiceManagerImpl> provider2) {
        return new FacilityUIModule_ProvideDCSServiceManagerFactory(facilityUIModule, provider, provider2);
    }

    public static DCSServiceManager provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<DCSServiceManagerImpl> provider2) {
        return proxyProvideDCSServiceManager(facilityUIModule, provider.get(), provider2.get());
    }

    public static DCSServiceManager proxyProvideDCSServiceManager(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, DCSServiceManagerImpl dCSServiceManagerImpl) {
        return (DCSServiceManager) Preconditions.checkNotNull(facilityUIModule.provideDCSServiceManager(proxyFactory, dCSServiceManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DCSServiceManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.dcsServiceManagerImplProvider);
    }
}
