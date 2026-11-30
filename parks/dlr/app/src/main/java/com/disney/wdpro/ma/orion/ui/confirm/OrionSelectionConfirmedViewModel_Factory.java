package com.disney.wdpro.ma.orion.ui.confirm;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.confirm.analytics.OrionSelectionConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedViewModel_Factory implements tk0.e<OrionSelectionConfirmedViewModel> {
    private final j<OrionSelectionConfirmedAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionScreenContentRepository<OrionSelectionConfirmedScreenContent>> contentRepositoryProvider;
    private final j<OrionLegalDetailsScreenNavigator> legalDetailsScreenNavigatorProvider;
    private final j<x> timeProvider;
    private final j<OrionSelectionConfirmedViewTypeFactory> viewTypeFactoryProvider;

    private OrionSelectionConfirmedViewModel_Factory(j<OrionSelectionConfirmedViewTypeFactory> jVar, j<OrionScreenContentRepository<OrionSelectionConfirmedScreenContent>> jVar2, j<OrionLegalDetailsScreenNavigator> jVar3, j<OrionSelectionConfirmedAnalyticsHelper> jVar4, j<x> jVar5) {
        this.viewTypeFactoryProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.legalDetailsScreenNavigatorProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static OrionSelectionConfirmedViewModel_Factory create(j<OrionSelectionConfirmedViewTypeFactory> jVar, j<OrionScreenContentRepository<OrionSelectionConfirmedScreenContent>> jVar2, j<OrionLegalDetailsScreenNavigator> jVar3, j<OrionSelectionConfirmedAnalyticsHelper> jVar4, j<x> jVar5) {
        return new OrionSelectionConfirmedViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionSelectionConfirmedViewModel newInstance(OrionSelectionConfirmedViewTypeFactory orionSelectionConfirmedViewTypeFactory, OrionScreenContentRepository<OrionSelectionConfirmedScreenContent> orionScreenContentRepository, OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, OrionSelectionConfirmedAnalyticsHelper orionSelectionConfirmedAnalyticsHelper, x xVar) {
        return new OrionSelectionConfirmedViewModel(orionSelectionConfirmedViewTypeFactory, orionScreenContentRepository, orionLegalDetailsScreenNavigator, orionSelectionConfirmedAnalyticsHelper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedViewModel m59get() {
        return newInstance((OrionSelectionConfirmedViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionScreenContentRepository) this.contentRepositoryProvider.get(), (OrionLegalDetailsScreenNavigator) this.legalDetailsScreenNavigatorProvider.get(), (OrionSelectionConfirmedAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
