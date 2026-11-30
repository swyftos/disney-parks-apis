package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideAssembleUpsellClientFactory implements Factory {
    private final Provider<AssembleUpsellManagerImpl> assembleUpsellClientImplProvider;
    private final FacilityUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public FacilityUIModule_ProvideAssembleUpsellClientFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<AssembleUpsellManagerImpl> provider2) {
        this.module = facilityUIModule;
        this.proxyFactoryProvider = provider;
        this.assembleUpsellClientImplProvider = provider2;
    }

    public static FacilityUIModule_ProvideAssembleUpsellClientFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<AssembleUpsellManagerImpl> provider2) {
        return new FacilityUIModule_ProvideAssembleUpsellClientFactory(facilityUIModule, provider, provider2);
    }

    public static AssembleUpsellManager provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<AssembleUpsellManagerImpl> provider2) {
        return proxyProvideAssembleUpsellClient(facilityUIModule, provider.get(), provider2.get());
    }

    public static AssembleUpsellManager proxyProvideAssembleUpsellClient(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, AssembleUpsellManagerImpl assembleUpsellManagerImpl) {
        return (AssembleUpsellManager) Preconditions.checkNotNull(facilityUIModule.provideAssembleUpsellClient(proxyFactory, assembleUpsellManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public AssembleUpsellManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.assembleUpsellClientImplProvider);
    }
}
