package com.disney.wdpro.facialpass.service.manager;

import com.disney.wdpro.facialpass.service.business.FacialPassApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialPassManagerImpl_Factory implements Factory {
    private final Provider<FacialPassApiClient> apiClientProvider;

    public FacialPassManagerImpl_Factory(Provider<FacialPassApiClient> provider) {
        this.apiClientProvider = provider;
    }

    public static FacialPassManagerImpl_Factory create(Provider<FacialPassApiClient> provider) {
        return new FacialPassManagerImpl_Factory(provider);
    }

    public static FacialPassManagerImpl newFacialPassManagerImpl(FacialPassApiClient facialPassApiClient) {
        return new FacialPassManagerImpl(facialPassApiClient);
    }

    public static FacialPassManagerImpl provideInstance(Provider<FacialPassApiClient> provider) {
        return new FacialPassManagerImpl(provider.get());
    }

    @Override // javax.inject.Provider
    public FacialPassManagerImpl get() {
        return provideInstance(this.apiClientProvider);
    }
}
