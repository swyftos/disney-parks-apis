package com.disney.wdpro.secommerce.ui.manager;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceDataManagerImpl_Factory implements e<SpecialEventCommerceDataManagerImpl> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<f> authenticationManagerProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<UserApiClient> userApiClientProvider;

    private SpecialEventCommerceDataManagerImpl_Factory(j<UserApiClient> jVar, j<AffiliationsCache> jVar2, j<f> jVar3, j<SpecialEventCommerceConfiguration> jVar4) {
        this.userApiClientProvider = jVar;
        this.affiliationsCacheProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.specialEventCommerceConfigurationProvider = jVar4;
    }

    public static SpecialEventCommerceDataManagerImpl_Factory create(j<UserApiClient> jVar, j<AffiliationsCache> jVar2, j<f> jVar3, j<SpecialEventCommerceConfiguration> jVar4) {
        return new SpecialEventCommerceDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static SpecialEventCommerceDataManagerImpl newInstance(UserApiClient userApiClient, AffiliationsCache affiliationsCache, f fVar, SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        return new SpecialEventCommerceDataManagerImpl(userApiClient, affiliationsCache, fVar, specialEventCommerceConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventCommerceDataManagerImpl m45get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get(), (f) this.authenticationManagerProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get());
    }
}
