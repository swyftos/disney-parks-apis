package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OppProfileManagerImpl_Factory implements e<OppProfileManagerImpl> {
    private final j<ProfileManager> profileManagerProvider;
    private final j<UserApiClient> userApiClientProvider;

    private OppProfileManagerImpl_Factory(j<UserApiClient> jVar, j<ProfileManager> jVar2) {
        this.userApiClientProvider = jVar;
        this.profileManagerProvider = jVar2;
    }

    public static OppProfileManagerImpl_Factory create(j<UserApiClient> jVar, j<ProfileManager> jVar2) {
        return new OppProfileManagerImpl_Factory(jVar, jVar2);
    }

    public static OppProfileManagerImpl newInstance(UserApiClient userApiClient, ProfileManager profileManager) {
        return new OppProfileManagerImpl(userApiClient, profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppProfileManagerImpl m424get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
