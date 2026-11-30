package com.disney.wdpro.sag.find_merchandise.presentation;

import com.disney.wdpro.sag.data.configuration.FindMerchandiseConfiguration;
import com.disney.wdpro.sag.find_merchandise.analytics.FindMerchProductDetailsPageAnalyticsManager;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FindMerchandiseFragmentViewModel_Factory implements tk0.e<FindMerchandiseFragmentViewModel> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<FindMerchProductDetailsPageAnalyticsManager> findMerchProductDetailsPageAnalyticsManagerProvider;
    private final tk0.j<FindMerchandiseConfiguration> findMerchandiseConfigurationProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.e> locationUtilsProvider;

    private FindMerchandiseFragmentViewModel_Factory(tk0.j<FindMerchandiseConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.e> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<FindMerchProductDetailsPageAnalyticsManager> jVar4) {
        this.findMerchandiseConfigurationProvider = jVar;
        this.locationUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.findMerchProductDetailsPageAnalyticsManagerProvider = jVar4;
    }

    public static FindMerchandiseFragmentViewModel_Factory create(tk0.j<FindMerchandiseConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.e> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<FindMerchProductDetailsPageAnalyticsManager> jVar4) {
        return new FindMerchandiseFragmentViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FindMerchandiseFragmentViewModel newInstance(FindMerchandiseConfiguration findMerchandiseConfiguration, com.disney.wdpro.commons.utils.e eVar, com.disney.wdpro.httpclient.authentication.f fVar, FindMerchProductDetailsPageAnalyticsManager findMerchProductDetailsPageAnalyticsManager) {
        return new FindMerchandiseFragmentViewModel(findMerchandiseConfiguration, eVar, fVar, findMerchProductDetailsPageAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FindMerchandiseFragmentViewModel m244get() {
        return newInstance((FindMerchandiseConfiguration) this.findMerchandiseConfigurationProvider.get(), (com.disney.wdpro.commons.utils.e) this.locationUtilsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (FindMerchProductDetailsPageAnalyticsManager) this.findMerchProductDetailsPageAnalyticsManagerProvider.get());
    }
}
