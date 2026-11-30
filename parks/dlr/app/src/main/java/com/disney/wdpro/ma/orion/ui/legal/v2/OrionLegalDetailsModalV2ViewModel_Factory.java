package com.disney.wdpro.ma.orion.ui.legal.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.orion.ui.legal.analytics.OrionLegalDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModalV2ViewModel_Factory implements e<OrionLegalDetailsModalV2ViewModel> {
    private final j<OrionLegalDetailsAnalyticsHelper> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionErrorMessageContentRepository> errorMessageContentRepositoryProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> screenContentRepositoryProvider;
    private final j<OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2>> screenContentRepositoryV2Provider;
    private final j<x> timeProvider;
    private final j<OrionLegalDetailsModalV2ViewItemsFactory> viewItemsFactoryProvider;

    private OrionLegalDetailsModalV2ViewModel_Factory(j<OrionLegalDetailsAnalyticsHelper> jVar, j<x> jVar2, j<OrionErrorMessageContentRepository> jVar3, j<OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2>> jVar4, j<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> jVar5, j<OrionLegalDetailsModalV2ViewItemsFactory> jVar6, j<MAParkAppConfiguration> jVar7, j<o> jVar8) {
        this.analyticsHelperProvider = jVar;
        this.timeProvider = jVar2;
        this.errorMessageContentRepositoryProvider = jVar3;
        this.screenContentRepositoryV2Provider = jVar4;
        this.screenContentRepositoryProvider = jVar5;
        this.viewItemsFactoryProvider = jVar6;
        this.parkAppConfigurationProvider = jVar7;
        this.crashHelperProvider = jVar8;
    }

    public static OrionLegalDetailsModalV2ViewModel_Factory create(j<OrionLegalDetailsAnalyticsHelper> jVar, j<x> jVar2, j<OrionErrorMessageContentRepository> jVar3, j<OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2>> jVar4, j<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> jVar5, j<OrionLegalDetailsModalV2ViewItemsFactory> jVar6, j<MAParkAppConfiguration> jVar7, j<o> jVar8) {
        return new OrionLegalDetailsModalV2ViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionLegalDetailsModalV2ViewModel newInstance(OrionLegalDetailsAnalyticsHelper orionLegalDetailsAnalyticsHelper, x xVar, OrionErrorMessageContentRepository orionErrorMessageContentRepository, OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> orionScreenContentRepository, OrionScreenContentRepository<OrionLegalDetailsScreenContent> orionScreenContentRepository2, OrionLegalDetailsModalV2ViewItemsFactory orionLegalDetailsModalV2ViewItemsFactory, MAParkAppConfiguration mAParkAppConfiguration, o oVar) {
        return new OrionLegalDetailsModalV2ViewModel(orionLegalDetailsAnalyticsHelper, xVar, orionErrorMessageContentRepository, orionScreenContentRepository, orionScreenContentRepository2, orionLegalDetailsModalV2ViewItemsFactory, mAParkAppConfiguration, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsModalV2ViewModel m468get() {
        return newInstance((OrionLegalDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (OrionErrorMessageContentRepository) this.errorMessageContentRepositoryProvider.get(), (OrionScreenContentRepository) this.screenContentRepositoryV2Provider.get(), (OrionScreenContentRepository) this.screenContentRepositoryProvider.get(), (OrionLegalDetailsModalV2ViewItemsFactory) this.viewItemsFactoryProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
