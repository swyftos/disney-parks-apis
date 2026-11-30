package com.disney.wdpro.profile_ui.listeners;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AffiliationsUpdater_Factory implements e<AffiliationsUpdater> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<f> authenticationManagerProvider;
    private final j<ProfileConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<UserApiClient> userApiClientProvider;

    private AffiliationsUpdater_Factory(j<AffiliationsCache> jVar, j<UserApiClient> jVar2, j<ProfileConfiguration> jVar3, j<f> jVar4, j<o> jVar5) {
        this.affiliationsCacheProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.configurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static AffiliationsUpdater_Factory create(j<AffiliationsCache> jVar, j<UserApiClient> jVar2, j<ProfileConfiguration> jVar3, j<f> jVar4, j<o> jVar5) {
        return new AffiliationsUpdater_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static AffiliationsUpdater newInstance(AffiliationsCache affiliationsCache, UserApiClient userApiClient, ProfileConfiguration profileConfiguration, f fVar, o oVar) {
        return new AffiliationsUpdater(affiliationsCache, userApiClient, profileConfiguration, fVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationsUpdater m530get() {
        return newInstance((AffiliationsCache) this.affiliationsCacheProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (ProfileConfiguration) this.configurationProvider.get(), (f) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
