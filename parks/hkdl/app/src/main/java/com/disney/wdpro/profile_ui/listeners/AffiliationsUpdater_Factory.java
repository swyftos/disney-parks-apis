package com.disney.wdpro.profile_ui.listeners;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.service.business.UserApiClient;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class AffiliationsUpdater_Factory implements e<AffiliationsUpdater> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<ProfileConfiguration> configurationProvider;
    private final j<n> crashHelperProvider;
    private final j<UserApiClient> userApiClientProvider;

    private AffiliationsUpdater_Factory(j<AffiliationsCache> jVar, j<UserApiClient> jVar2, j<ProfileConfiguration> jVar3, j<AuthenticationManager> jVar4, j<n> jVar5) {
        this.affiliationsCacheProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.configurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static AffiliationsUpdater_Factory create(j<AffiliationsCache> jVar, j<UserApiClient> jVar2, j<ProfileConfiguration> jVar3, j<AuthenticationManager> jVar4, j<n> jVar5) {
        return new AffiliationsUpdater_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static AffiliationsUpdater newInstance(AffiliationsCache affiliationsCache, UserApiClient userApiClient, ProfileConfiguration profileConfiguration, AuthenticationManager authenticationManager, n nVar) {
        return new AffiliationsUpdater(affiliationsCache, userApiClient, profileConfiguration, authenticationManager, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationsUpdater m44get() {
        return newInstance((AffiliationsCache) this.affiliationsCacheProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (ProfileConfiguration) this.configurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (n) this.crashHelperProvider.get());
    }
}
