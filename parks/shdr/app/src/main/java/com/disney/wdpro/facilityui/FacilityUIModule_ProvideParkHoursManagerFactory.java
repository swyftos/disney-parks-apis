package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideParkHoursManagerFactory implements Factory {
    private final FacilityUIModule module;
    private final Provider<ParkHoursManagerImpl> parkHoursManagerProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public FacilityUIModule_ProvideParkHoursManagerFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<ParkHoursManagerImpl> provider2) {
        this.module = facilityUIModule;
        this.proxyFactoryProvider = provider;
        this.parkHoursManagerProvider = provider2;
    }

    public static FacilityUIModule_ProvideParkHoursManagerFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<ParkHoursManagerImpl> provider2) {
        return new FacilityUIModule_ProvideParkHoursManagerFactory(facilityUIModule, provider, provider2);
    }

    public static ParkHoursManager provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<ParkHoursManagerImpl> provider2) {
        return proxyProvideParkHoursManager(facilityUIModule, provider.get(), provider2.get());
    }

    public static ParkHoursManager proxyProvideParkHoursManager(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, ParkHoursManagerImpl parkHoursManagerImpl) {
        return (ParkHoursManager) Preconditions.checkNotNull(facilityUIModule.provideParkHoursManager(proxyFactory, parkHoursManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ParkHoursManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.parkHoursManagerProvider);
    }
}
