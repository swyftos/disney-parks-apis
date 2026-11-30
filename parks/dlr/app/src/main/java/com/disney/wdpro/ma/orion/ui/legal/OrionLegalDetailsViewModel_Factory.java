package com.disney.wdpro.ma.orion.ui.legal;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.ui.legal.analytics.OrionLegalDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsViewModel_Factory implements e<OrionLegalDetailsViewModel> {
    private final j<OrionLegalDetailsAnalyticsHelper> analyticsHelperProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> screenContentRepositoryProvider;
    private final j<x> timeProvider;
    private final j<OrionLegalDetailsViewItemsFactory> viewItemsFactoryProvider;

    private OrionLegalDetailsViewModel_Factory(j<OrionLegalDetailsViewItemsFactory> jVar, j<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> jVar2, j<OrionLegalDetailsAnalyticsHelper> jVar3, j<x> jVar4, j<MAParkAppConfiguration> jVar5) {
        this.viewItemsFactoryProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.timeProvider = jVar4;
        this.maParkAppConfigurationProvider = jVar5;
    }

    public static OrionLegalDetailsViewModel_Factory create(j<OrionLegalDetailsViewItemsFactory> jVar, j<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> jVar2, j<OrionLegalDetailsAnalyticsHelper> jVar3, j<x> jVar4, j<MAParkAppConfiguration> jVar5) {
        return new OrionLegalDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionLegalDetailsViewModel newInstance(OrionLegalDetailsViewItemsFactory orionLegalDetailsViewItemsFactory, OrionScreenContentRepository<OrionLegalDetailsScreenContent> orionScreenContentRepository, OrionLegalDetailsAnalyticsHelper orionLegalDetailsAnalyticsHelper, x xVar, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionLegalDetailsViewModel(orionLegalDetailsViewItemsFactory, orionScreenContentRepository, orionLegalDetailsAnalyticsHelper, xVar, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsViewModel m459get() {
        return newInstance((OrionLegalDetailsViewItemsFactory) this.viewItemsFactoryProvider.get(), (OrionScreenContentRepository) this.screenContentRepositoryProvider.get(), (OrionLegalDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
