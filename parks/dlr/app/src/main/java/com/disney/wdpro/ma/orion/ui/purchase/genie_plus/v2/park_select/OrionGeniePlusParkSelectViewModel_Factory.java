package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.OrionGeniePlusParkSelectAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.factory.OrionGeniePlusParkSelectViewFactory;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.navigation.OrionGeniePlusParkSelectNavOutputs;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectViewModel_Factory implements e<OrionGeniePlusParkSelectViewModel> {
    private final j<OrionGeniePlusParkSelectAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionEligibleExperiencesScreenNavigator> eligibleExperiencesScreenNavigatorProvider;
    private final j<OrionGeniePlusParkSelectNavOutputs> navOutputsProvider;
    private final j<MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent>> screenContentRepositoryProvider;
    private final j<x> timeProvider;
    private final j<OrionGeniePlusParkSelectViewFactory> viewItemsFactoryProvider;

    private OrionGeniePlusParkSelectViewModel_Factory(j<MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent>> jVar, j<OrionGeniePlusParkSelectViewFactory> jVar2, j<OrionEligibleExperiencesScreenNavigator> jVar3, j<OrionGeniePlusParkSelectNavOutputs> jVar4, j<x> jVar5, j<OrionGeniePlusParkSelectAnalyticsHelper> jVar6) {
        this.screenContentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.eligibleExperiencesScreenNavigatorProvider = jVar3;
        this.navOutputsProvider = jVar4;
        this.timeProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
    }

    public static OrionGeniePlusParkSelectViewModel_Factory create(j<MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent>> jVar, j<OrionGeniePlusParkSelectViewFactory> jVar2, j<OrionEligibleExperiencesScreenNavigator> jVar3, j<OrionGeniePlusParkSelectNavOutputs> jVar4, j<x> jVar5, j<OrionGeniePlusParkSelectAnalyticsHelper> jVar6) {
        return new OrionGeniePlusParkSelectViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionGeniePlusParkSelectViewModel newInstance(MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> mAScreenContentSuspendRepository, OrionGeniePlusParkSelectViewFactory orionGeniePlusParkSelectViewFactory, OrionEligibleExperiencesScreenNavigator orionEligibleExperiencesScreenNavigator, OrionGeniePlusParkSelectNavOutputs orionGeniePlusParkSelectNavOutputs, x xVar, OrionGeniePlusParkSelectAnalyticsHelper orionGeniePlusParkSelectAnalyticsHelper) {
        return new OrionGeniePlusParkSelectViewModel(mAScreenContentSuspendRepository, orionGeniePlusParkSelectViewFactory, orionEligibleExperiencesScreenNavigator, orionGeniePlusParkSelectNavOutputs, xVar, orionGeniePlusParkSelectAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusParkSelectViewModel m759get() {
        return newInstance((MAScreenContentSuspendRepository) this.screenContentRepositoryProvider.get(), (OrionGeniePlusParkSelectViewFactory) this.viewItemsFactoryProvider.get(), (OrionEligibleExperiencesScreenNavigator) this.eligibleExperiencesScreenNavigatorProvider.get(), (OrionGeniePlusParkSelectNavOutputs) this.navOutputsProvider.get(), (x) this.timeProvider.get(), (OrionGeniePlusParkSelectAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
