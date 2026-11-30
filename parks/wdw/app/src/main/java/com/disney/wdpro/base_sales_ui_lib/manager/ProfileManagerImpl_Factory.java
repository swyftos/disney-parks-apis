package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;

/* JADX INFO: loaded from: classes34.dex */
public final class ProfileManagerImpl_Factory implements jm0.e<ProfileManagerImpl> {
    private final jm0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> originalProfileManagerProvider;
    private final jm0.j<PaymentApiClient> paymentApiClientProvider;
    private final jm0.j<UserApiClient> userApiClientProvider;

    private ProfileManagerImpl_Factory(jm0.j<UserApiClient> jVar, jm0.j<PaymentApiClient> jVar2, jm0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar3) {
        this.userApiClientProvider = jVar;
        this.paymentApiClientProvider = jVar2;
        this.originalProfileManagerProvider = jVar3;
    }

    public static ProfileManagerImpl_Factory create(jm0.j<UserApiClient> jVar, jm0.j<PaymentApiClient> jVar2, jm0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar3) {
        return new ProfileManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileManagerImpl newInstance(UserApiClient userApiClient, PaymentApiClient paymentApiClient, com.disney.wdpro.profile_ui.manager.ProfileManager profileManager) {
        return new ProfileManagerImpl(userApiClient, paymentApiClient, profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManagerImpl m15get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (PaymentApiClient) this.paymentApiClientProvider.get(), (com.disney.wdpro.profile_ui.manager.ProfileManager) this.originalProfileManagerProvider.get());
    }
}
