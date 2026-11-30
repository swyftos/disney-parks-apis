package com.disney.wdpro.smed_ui.service.business;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.smed_ui.model.SmedEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class HarmonyApiClientImpl_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<SmedEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;
    private final Provider<Time> timeProvider;

    public HarmonyApiClientImpl_Factory(Provider<SmedEnvironment> provider, Provider<OAuthApiClient> provider2, Provider<Time> provider3, Provider<ACPUtils> provider4) {
        this.environmentProvider = provider;
        this.oAuthApiClientProvider = provider2;
        this.timeProvider = provider3;
        this.acpUtilsProvider = provider4;
    }

    public static HarmonyApiClientImpl_Factory create(Provider<SmedEnvironment> provider, Provider<OAuthApiClient> provider2, Provider<Time> provider3, Provider<ACPUtils> provider4) {
        return new HarmonyApiClientImpl_Factory(provider, provider2, provider3, provider4);
    }

    public static HarmonyApiClientImpl newHarmonyApiClientImpl(SmedEnvironment smedEnvironment, OAuthApiClient oAuthApiClient, Time time, ACPUtils aCPUtils) {
        return new HarmonyApiClientImpl(smedEnvironment, oAuthApiClient, time, aCPUtils);
    }

    public static HarmonyApiClientImpl provideInstance(Provider<SmedEnvironment> provider, Provider<OAuthApiClient> provider2, Provider<Time> provider3, Provider<ACPUtils> provider4) {
        return new HarmonyApiClientImpl(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public HarmonyApiClientImpl get() {
        return provideInstance(this.environmentProvider, this.oAuthApiClientProvider, this.timeProvider, this.acpUtilsProvider);
    }
}
