package com.disney.wdpro.smed_ui.service.manager;

import com.disney.wdpro.smed_ui.service.business.HarmonyApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class HarmonyManagerImpl_Factory implements Factory {
    private final Provider<HarmonyApiClient> apiClientProvider;

    public HarmonyManagerImpl_Factory(Provider<HarmonyApiClient> provider) {
        this.apiClientProvider = provider;
    }

    public static HarmonyManagerImpl_Factory create(Provider<HarmonyApiClient> provider) {
        return new HarmonyManagerImpl_Factory(provider);
    }

    public static HarmonyManagerImpl newHarmonyManagerImpl(HarmonyApiClient harmonyApiClient) {
        return new HarmonyManagerImpl(harmonyApiClient);
    }

    public static HarmonyManagerImpl provideInstance(Provider<HarmonyApiClient> provider) {
        return new HarmonyManagerImpl(provider.get());
    }

    @Override // javax.inject.Provider
    public HarmonyManagerImpl get() {
        return provideInstance(this.apiClientProvider);
    }
}
