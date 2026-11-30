package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileManagerAsyncApiCallsImpl_Factory implements tk0.e<ProfileManagerAsyncApiCallsImpl> {
    private final j<n> parkAppConfigurationProvider;
    private final j<PaymentApiClient> paymentApiClientProvider;
    private final j<UserApiClient> userApiClientProvider;

    private ProfileManagerAsyncApiCallsImpl_Factory(j<n> jVar, j<UserApiClient> jVar2, j<PaymentApiClient> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.paymentApiClientProvider = jVar3;
    }

    public static ProfileManagerAsyncApiCallsImpl_Factory create(j<n> jVar, j<UserApiClient> jVar2, j<PaymentApiClient> jVar3) {
        return new ProfileManagerAsyncApiCallsImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileManagerAsyncApiCallsImpl newInstance(n nVar, UserApiClient userApiClient, PaymentApiClient paymentApiClient) {
        return new ProfileManagerAsyncApiCallsImpl(nVar, userApiClient, paymentApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManagerAsyncApiCallsImpl m534get() {
        return newInstance((n) this.parkAppConfigurationProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (PaymentApiClient) this.paymentApiClientProvider.get());
    }
}
