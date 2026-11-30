package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.business.AssembleUpsellDecoder;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AssembleUpsellManagerImpl_Factory implements Factory {
    private final Provider<AssembleUpsellDecoder> assembleUpsellDecoderProvider;
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public AssembleUpsellManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2, Provider<AssembleUpsellDecoder> provider3) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.assembleUpsellDecoderProvider = provider3;
    }

    public static AssembleUpsellManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2, Provider<AssembleUpsellDecoder> provider3) {
        return new AssembleUpsellManagerImpl_Factory(provider, provider2, provider3);
    }

    public static AssembleUpsellManagerImpl newAssembleUpsellManagerImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment, AssembleUpsellDecoder assembleUpsellDecoder) {
        return new AssembleUpsellManagerImpl(oAuthApiClient, facilityEnvironment, assembleUpsellDecoder);
    }

    public static AssembleUpsellManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2, Provider<AssembleUpsellDecoder> provider3) {
        return new AssembleUpsellManagerImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public AssembleUpsellManagerImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider, this.assembleUpsellDecoderProvider);
    }
}
