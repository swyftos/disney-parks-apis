package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class ProfileManagerImpl_Factory implements e<ProfileManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<PaymentApiClient> paymentApiClientProvider;
    private final j<com.disney.wdpro.profile_ui.manager.ProfileManager> profileManagerProvider;
    private final j<UserApiClient> userApiClientProvider;

    private ProfileManagerImpl_Factory(j<UserApiClient> jVar, j<PaymentApiClient> jVar2, j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar3, j<AuthenticationManager> jVar4) {
        this.userApiClientProvider = jVar;
        this.paymentApiClientProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static ProfileManagerImpl_Factory create(j<UserApiClient> jVar, j<PaymentApiClient> jVar2, j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar3, j<AuthenticationManager> jVar4) {
        return new ProfileManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ProfileManagerImpl newInstance(UserApiClient userApiClient, PaymentApiClient paymentApiClient, com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, AuthenticationManager authenticationManager) {
        return new ProfileManagerImpl(userApiClient, paymentApiClient, profileManager, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManagerImpl m79get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (PaymentApiClient) this.paymentApiClientProvider.get(), (com.disney.wdpro.profile_ui.manager.ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
