package com.disney.wdpro.sag.find_merchandise.presentation;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.data.configuration.FindMerchandiseConfiguration;
import com.disney.wdpro.sag.find_merchandise.analytics.FindMerchProductDetailsPageAnalyticsManager;

/* JADX INFO: loaded from: classes27.dex */
public final class FindMerchandiseFragmentViewModel_Factory implements jm0.e<FindMerchandiseFragmentViewModel> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<FindMerchProductDetailsPageAnalyticsManager> findMerchProductDetailsPageAnalyticsManagerProvider;
    private final jm0.j<FindMerchandiseConfiguration> findMerchandiseConfigurationProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.e> locationUtilsProvider;

    private FindMerchandiseFragmentViewModel_Factory(jm0.j<FindMerchandiseConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.e> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<FindMerchProductDetailsPageAnalyticsManager> jVar4) {
        this.findMerchandiseConfigurationProvider = jVar;
        this.locationUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.findMerchProductDetailsPageAnalyticsManagerProvider = jVar4;
    }

    public static FindMerchandiseFragmentViewModel_Factory create(jm0.j<FindMerchandiseConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.e> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<FindMerchProductDetailsPageAnalyticsManager> jVar4) {
        return new FindMerchandiseFragmentViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FindMerchandiseFragmentViewModel newInstance(FindMerchandiseConfiguration findMerchandiseConfiguration, com.disney.wdpro.commons.utils.e eVar, AuthenticationManager authenticationManager, FindMerchProductDetailsPageAnalyticsManager findMerchProductDetailsPageAnalyticsManager) {
        return new FindMerchandiseFragmentViewModel(findMerchandiseConfiguration, eVar, authenticationManager, findMerchProductDetailsPageAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FindMerchandiseFragmentViewModel m145get() {
        return newInstance((FindMerchandiseConfiguration) this.findMerchandiseConfigurationProvider.get(), (com.disney.wdpro.commons.utils.e) this.locationUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (FindMerchProductDetailsPageAnalyticsManager) this.findMerchProductDetailsPageAnalyticsManagerProvider.get());
    }
}
