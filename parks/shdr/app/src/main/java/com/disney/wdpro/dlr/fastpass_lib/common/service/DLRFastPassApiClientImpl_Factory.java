package com.disney.wdpro.dlr.fastpass_lib.common.service;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassApiClientImpl_Factory implements Factory {
    private final Provider<DLRFastPassEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;
    private final Provider<Time> timeProvider;

    public DLRFastPassApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<DLRFastPassEnvironment> provider2, Provider<Time> provider3) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.timeProvider = provider3;
    }

    public static DLRFastPassApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<DLRFastPassEnvironment> provider2, Provider<Time> provider3) {
        return new DLRFastPassApiClientImpl_Factory(provider, provider2, provider3);
    }

    public static DLRFastPassApiClientImpl newDLRFastPassApiClientImpl(OAuthApiClient oAuthApiClient, DLRFastPassEnvironment dLRFastPassEnvironment, Time time) {
        return new DLRFastPassApiClientImpl(oAuthApiClient, dLRFastPassEnvironment, time);
    }

    public static DLRFastPassApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<DLRFastPassEnvironment> provider2, Provider<Time> provider3) {
        return new DLRFastPassApiClientImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public DLRFastPassApiClientImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider, this.timeProvider);
    }
}
