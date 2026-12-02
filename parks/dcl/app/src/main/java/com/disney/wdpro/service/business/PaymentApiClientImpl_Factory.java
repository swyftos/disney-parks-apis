package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class PaymentApiClientImpl_Factory implements Factory<PaymentApiClientImpl> {
    private final Provider<OAuthApiClient> clientProvider;
    private final Provider<ProfileEnvironment> environmentProvider;

    private PaymentApiClientImpl_Factory(Provider<OAuthApiClient> clientProvider, Provider<ProfileEnvironment> environmentProvider) {
        this.clientProvider = clientProvider;
        this.environmentProvider = environmentProvider;
    }

    @Override // javax.inject.Provider
    public PaymentApiClientImpl get() {
        return newInstance(this.clientProvider.get(), this.environmentProvider.get());
    }

    public static PaymentApiClientImpl_Factory create(Provider<OAuthApiClient> clientProvider, Provider<ProfileEnvironment> environmentProvider) {
        return new PaymentApiClientImpl_Factory(clientProvider, environmentProvider);
    }

    public static PaymentApiClientImpl newInstance(OAuthApiClient client, ProfileEnvironment environment) {
        return new PaymentApiClientImpl(client, environment);
    }
}
