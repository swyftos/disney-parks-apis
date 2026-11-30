package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideFinderReminderCallManagerFactory implements Factory {
    private final Provider<FinderReminderCallManagerImpl> finderReminderCallManagerImplProvider;
    private final FacilityUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public FacilityUIModule_ProvideFinderReminderCallManagerFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<FinderReminderCallManagerImpl> provider2) {
        this.module = facilityUIModule;
        this.proxyFactoryProvider = provider;
        this.finderReminderCallManagerImplProvider = provider2;
    }

    public static FacilityUIModule_ProvideFinderReminderCallManagerFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<FinderReminderCallManagerImpl> provider2) {
        return new FacilityUIModule_ProvideFinderReminderCallManagerFactory(facilityUIModule, provider, provider2);
    }

    public static FinderReminderCallManager provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<FinderReminderCallManagerImpl> provider2) {
        return proxyProvideFinderReminderCallManager(facilityUIModule, provider.get(), provider2.get());
    }

    public static FinderReminderCallManager proxyProvideFinderReminderCallManager(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, FinderReminderCallManagerImpl finderReminderCallManagerImpl) {
        return (FinderReminderCallManager) Preconditions.checkNotNull(facilityUIModule.provideFinderReminderCallManager(proxyFactory, finderReminderCallManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FinderReminderCallManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.finderReminderCallManagerImplProvider);
    }
}
