package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanManagerImpl_Factory implements Factory {
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public MyPlanManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static MyPlanManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new MyPlanManagerImpl_Factory(provider, provider2);
    }

    public static MyPlanManagerImpl newMyPlanManagerImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        return new MyPlanManagerImpl(oAuthApiClient, facilityEnvironment);
    }

    public static MyPlanManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new MyPlanManagerImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public MyPlanManagerImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider);
    }
}
