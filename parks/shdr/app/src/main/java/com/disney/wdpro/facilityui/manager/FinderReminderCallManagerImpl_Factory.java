package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderReminderCallManagerImpl_Factory implements Factory {
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public FinderReminderCallManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static FinderReminderCallManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new FinderReminderCallManagerImpl_Factory(provider, provider2);
    }

    public static FinderReminderCallManagerImpl newFinderReminderCallManagerImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        return new FinderReminderCallManagerImpl(oAuthApiClient, facilityEnvironment);
    }

    public static FinderReminderCallManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacilityEnvironment> provider2) {
        return new FinderReminderCallManagerImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FinderReminderCallManagerImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider);
    }
}
