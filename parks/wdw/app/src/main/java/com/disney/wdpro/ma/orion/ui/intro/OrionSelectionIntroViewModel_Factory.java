package com.disney.wdpro.ma.orion.ui.intro;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.intro.analytics.OrionIntroAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.intro.navigation.OrionSelectionIntroNavOutputs;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionSelectionIntroViewModel_Factory implements e<OrionSelectionIntroViewModel> {
    private final j<OrionIntroAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionScreenContentRepository<OrionIntroScreenContent>> contentRepositoryProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<ScreenNavigationHelper> navigationHelperProvider;
    private final j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final j<OrionSelectionIntroNavOutputs> orionSelectionIntroNavOutputsProvider;
    private final j<x> timeProvider;

    private OrionSelectionIntroViewModel_Factory(j<OrionScreenContentRepository<OrionIntroScreenContent>> jVar, j<ScreenNavigationHelper> jVar2, j<OrionIntroAnalyticsHelper> jVar3, j<OrionGenieOnboarding> jVar4, j<m> jVar5, j<x> jVar6, j<OrionSelectionIntroNavOutputs> jVar7) {
        this.contentRepositoryProvider = jVar;
        this.navigationHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.orionGenieOnboardingProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.timeProvider = jVar6;
        this.orionSelectionIntroNavOutputsProvider = jVar7;
    }

    public static OrionSelectionIntroViewModel_Factory create(j<OrionScreenContentRepository<OrionIntroScreenContent>> jVar, j<ScreenNavigationHelper> jVar2, j<OrionIntroAnalyticsHelper> jVar3, j<OrionGenieOnboarding> jVar4, j<m> jVar5, j<x> jVar6, j<OrionSelectionIntroNavOutputs> jVar7) {
        return new OrionSelectionIntroViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OrionSelectionIntroViewModel newInstance(OrionScreenContentRepository<OrionIntroScreenContent> orionScreenContentRepository, ScreenNavigationHelper screenNavigationHelper, OrionIntroAnalyticsHelper orionIntroAnalyticsHelper, OrionGenieOnboarding orionGenieOnboarding, m mVar, x xVar, OrionSelectionIntroNavOutputs orionSelectionIntroNavOutputs) {
        return new OrionSelectionIntroViewModel(orionScreenContentRepository, screenNavigationHelper, orionIntroAnalyticsHelper, orionGenieOnboarding, mVar, xVar, orionSelectionIntroNavOutputs);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionIntroViewModel m440get() {
        return newInstance((OrionScreenContentRepository) this.contentRepositoryProvider.get(), (ScreenNavigationHelper) this.navigationHelperProvider.get(), (OrionIntroAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get(), (m) this.facilityRepositoryProvider.get(), (x) this.timeProvider.get(), (OrionSelectionIntroNavOutputs) this.orionSelectionIntroNavOutputsProvider.get());
    }
}
