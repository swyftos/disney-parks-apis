package com.disney.wdpro.park;

import com.disney.wdpro.facility.business.DSPScheduleApiClient;
import com.disney.wdpro.facility.business.DSPScheduleApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideDSPScheduleApiClientFactory implements Factory {
    private final Provider<DSPScheduleApiClientImpl> dspScheduleApiClientProvider;
    private final ParkLibModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ParkLibModule_ProvideDSPScheduleApiClientFactory(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<DSPScheduleApiClientImpl> provider2) {
        this.module = parkLibModule;
        this.proxyFactoryProvider = provider;
        this.dspScheduleApiClientProvider = provider2;
    }

    public static ParkLibModule_ProvideDSPScheduleApiClientFactory create(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<DSPScheduleApiClientImpl> provider2) {
        return new ParkLibModule_ProvideDSPScheduleApiClientFactory(parkLibModule, provider, provider2);
    }

    public static DSPScheduleApiClient provideInstance(ParkLibModule parkLibModule, Provider<ProxyFactory> provider, Provider<DSPScheduleApiClientImpl> provider2) {
        return proxyProvideDSPScheduleApiClient(parkLibModule, provider.get(), provider2.get());
    }

    public static DSPScheduleApiClient proxyProvideDSPScheduleApiClient(ParkLibModule parkLibModule, ProxyFactory proxyFactory, DSPScheduleApiClientImpl dSPScheduleApiClientImpl) {
        return (DSPScheduleApiClient) Preconditions.checkNotNull(parkLibModule.provideDSPScheduleApiClient(proxyFactory, dSPScheduleApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DSPScheduleApiClient get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.dspScheduleApiClientProvider);
    }
}
