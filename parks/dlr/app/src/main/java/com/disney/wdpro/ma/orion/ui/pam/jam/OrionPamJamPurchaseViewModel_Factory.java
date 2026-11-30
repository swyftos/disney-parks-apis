package com.disney.wdpro.ma.orion.ui.pam.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.pam.jam.analytics.OrionPamJamAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pam.jam.factory.OrionPamJamPurchaseViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseViewModel_Factory implements e<OrionPamJamPurchaseViewModel> {
    private final j<OrionPamJamAnalyticsHelper> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final j<OrionPamJamPurchaseScreenNavigator> pamJamPurchaseScreenNavigatorProvider;
    private final j<MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent>> screenContentRepositoryProvider;
    private final j<x> timeProvider;
    private final j<OrionPamJamPurchaseViewTypeFactory> viewItemsFactoryProvider;

    private OrionPamJamPurchaseViewModel_Factory(j<MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent>> jVar, j<OrionPamJamPurchaseViewTypeFactory> jVar2, j<OrionPamJamPurchaseScreenNavigator> jVar3, j<OrionInternalDeepLinks> jVar4, j<o> jVar5, j<PamFlowTypeRepository> jVar6, j<OrionPamJamAnalyticsHelper> jVar7, j<x> jVar8) {
        this.screenContentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.pamJamPurchaseScreenNavigatorProvider = jVar3;
        this.orionInternalDeepLinksProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.pamFlowTypeRepositoryProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.timeProvider = jVar8;
    }

    public static OrionPamJamPurchaseViewModel_Factory create(j<MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent>> jVar, j<OrionPamJamPurchaseViewTypeFactory> jVar2, j<OrionPamJamPurchaseScreenNavigator> jVar3, j<OrionInternalDeepLinks> jVar4, j<o> jVar5, j<PamFlowTypeRepository> jVar6, j<OrionPamJamAnalyticsHelper> jVar7, j<x> jVar8) {
        return new OrionPamJamPurchaseViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionPamJamPurchaseViewModel newInstance(MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent> mAScreenContentSuspendRepository, OrionPamJamPurchaseViewTypeFactory orionPamJamPurchaseViewTypeFactory, OrionPamJamPurchaseScreenNavigator orionPamJamPurchaseScreenNavigator, OrionInternalDeepLinks orionInternalDeepLinks, o oVar, PamFlowTypeRepository pamFlowTypeRepository, OrionPamJamAnalyticsHelper orionPamJamAnalyticsHelper, x xVar) {
        return new OrionPamJamPurchaseViewModel(mAScreenContentSuspendRepository, orionPamJamPurchaseViewTypeFactory, orionPamJamPurchaseScreenNavigator, orionInternalDeepLinks, oVar, pamFlowTypeRepository, orionPamJamAnalyticsHelper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamJamPurchaseViewModel m552get() {
        return newInstance((MAScreenContentSuspendRepository) this.screenContentRepositoryProvider.get(), (OrionPamJamPurchaseViewTypeFactory) this.viewItemsFactoryProvider.get(), (OrionPamJamPurchaseScreenNavigator) this.pamJamPurchaseScreenNavigatorProvider.get(), (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get(), (o) this.crashHelperProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get(), (OrionPamJamAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
