package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.manager.MyPlanManager;
import com.disney.wdpro.facilityui.manager.MyPlanManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideMyPlanManagerFactory implements Factory {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<MyPlanManagerImpl> managerProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideMyPlanManagerFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<MyPlanManagerImpl> provider2) {
        this.module = facilityUIModule;
        this.factoryProvider = provider;
        this.managerProvider = provider2;
    }

    public static FacilityUIModule_ProvideMyPlanManagerFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<MyPlanManagerImpl> provider2) {
        return new FacilityUIModule_ProvideMyPlanManagerFactory(facilityUIModule, provider, provider2);
    }

    public static MyPlanManager provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<MyPlanManagerImpl> provider2) {
        return proxyProvideMyPlanManager(facilityUIModule, provider.get(), provider2.get());
    }

    public static MyPlanManager proxyProvideMyPlanManager(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, MyPlanManagerImpl myPlanManagerImpl) {
        return (MyPlanManager) Preconditions.checkNotNull(facilityUIModule.provideMyPlanManager(proxyFactory, myPlanManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyPlanManager get() {
        return provideInstance(this.module, this.factoryProvider, this.managerProvider);
    }
}
