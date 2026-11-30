package com.disney.wdpro.facilityui;

import com.disney.wdpro.facility.business.MenuApiClient;
import com.disney.wdpro.facility.business.MenuApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideMenuApiClientFactory implements Factory {
    private final Provider<MenuApiClientImpl> menuApiClientProvider;
    private final FacilityUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public FacilityUIModule_ProvideMenuApiClientFactory(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<MenuApiClientImpl> provider2) {
        this.module = facilityUIModule;
        this.proxyFactoryProvider = provider;
        this.menuApiClientProvider = provider2;
    }

    public static FacilityUIModule_ProvideMenuApiClientFactory create(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<MenuApiClientImpl> provider2) {
        return new FacilityUIModule_ProvideMenuApiClientFactory(facilityUIModule, provider, provider2);
    }

    public static MenuApiClient provideInstance(FacilityUIModule facilityUIModule, Provider<ProxyFactory> provider, Provider<MenuApiClientImpl> provider2) {
        return proxyProvideMenuApiClient(facilityUIModule, provider.get(), provider2.get());
    }

    public static MenuApiClient proxyProvideMenuApiClient(FacilityUIModule facilityUIModule, ProxyFactory proxyFactory, MenuApiClientImpl menuApiClientImpl) {
        return (MenuApiClient) Preconditions.checkNotNull(facilityUIModule.provideMenuApiClient(proxyFactory, menuApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MenuApiClient get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.menuApiClientProvider);
    }
}
