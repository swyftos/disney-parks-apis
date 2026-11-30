package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ProfileManagerImpl_Factory implements e<ProfileManagerImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<PaymentApiClient> paymentApiClientProvider;
    private final j<com.disney.wdpro.profile_ui.manager.ProfileManager> profileManagerProvider;
    private final j<UserApiClient> userApiClientProvider;

    private ProfileManagerImpl_Factory(j<UserApiClient> jVar, j<PaymentApiClient> jVar2, j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar3, j<f> jVar4) {
        this.userApiClientProvider = jVar;
        this.paymentApiClientProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static ProfileManagerImpl_Factory create(j<UserApiClient> jVar, j<PaymentApiClient> jVar2, j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar3, j<f> jVar4) {
        return new ProfileManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ProfileManagerImpl newInstance(UserApiClient userApiClient, PaymentApiClient paymentApiClient, com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, f fVar) {
        return new ProfileManagerImpl(userApiClient, paymentApiClient, profileManager, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManagerImpl m43get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (PaymentApiClient) this.paymentApiClientProvider.get(), (com.disney.wdpro.profile_ui.manager.ProfileManager) this.profileManagerProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
