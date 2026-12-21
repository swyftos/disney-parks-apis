package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileManagerAsyncApiCallsImpl_Factory implements Factory<ProfileManagerAsyncApiCallsImpl> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<PaymentApiClient> paymentApiClientProvider;
    private final Provider<UserApiClient> userApiClientProvider;

    public ProfileManagerAsyncApiCallsImpl_Factory(Provider<ParkAppConfiguration> provider, Provider<UserApiClient> provider2, Provider<PaymentApiClient> provider3) {
        this.parkAppConfigurationProvider = provider;
        this.userApiClientProvider = provider2;
        this.paymentApiClientProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ProfileManagerAsyncApiCallsImpl get() {
        return newInstance(this.parkAppConfigurationProvider.get(), this.userApiClientProvider.get(), this.paymentApiClientProvider.get());
    }

    public static ProfileManagerAsyncApiCallsImpl_Factory create(Provider<ParkAppConfiguration> provider, Provider<UserApiClient> provider2, Provider<PaymentApiClient> provider3) {
        return new ProfileManagerAsyncApiCallsImpl_Factory(provider, provider2, provider3);
    }

    public static ProfileManagerAsyncApiCallsImpl newInstance(ParkAppConfiguration parkAppConfiguration, UserApiClient userApiClient, PaymentApiClient paymentApiClient) {
        return new ProfileManagerAsyncApiCallsImpl(parkAppConfiguration, userApiClient, paymentApiClient);
    }
}
