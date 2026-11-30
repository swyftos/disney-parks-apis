package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionMultiVQDeepLinkExceptionHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionVQPreExistingViewHelper_Factory implements e<OrionVQPreExistingViewHelper> {
    private final j<OrionActionItemAccessibilityHelper> actionItemAccessibilityHelperProvider;
    private final j<OrionExperienceAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionTipBoardCardColorsHelper> colorsHelperProvider;
    private final j<CustomAssetColorHelper> customProductIconHelperProvider;
    private final j<OrionHubExperienceModalNavigationHelper> hubNavigationHelperProvider;
    private final j<OrionMultiVQDeepLinkExceptionHelper> multiVqExceptionHelperProvider;
    private final j<OrionBookedExperienceAnalyticsHelper> orionBookedExperienceAnalyticsHelperProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private OrionVQPreExistingViewHelper_Factory(j<x> jVar, j<OrionExperienceAnalyticsHelper> jVar2, j<OrionTipBoardCardColorsHelper> jVar3, j<OrionActionItemAccessibilityHelper> jVar4, j<OrionExperienceProductStringHelper> jVar5, j<CustomAssetColorHelper> jVar6, j<OrionBookedExperienceAnalyticsHelper> jVar7, j<OrionHubExperienceModalNavigationHelper> jVar8, j<OrionMultiVQDeepLinkExceptionHelper> jVar9) {
        this.timeProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.colorsHelperProvider = jVar3;
        this.actionItemAccessibilityHelperProvider = jVar4;
        this.productStringHelperProvider = jVar5;
        this.customProductIconHelperProvider = jVar6;
        this.orionBookedExperienceAnalyticsHelperProvider = jVar7;
        this.hubNavigationHelperProvider = jVar8;
        this.multiVqExceptionHelperProvider = jVar9;
    }

    public static OrionVQPreExistingViewHelper_Factory create(j<x> jVar, j<OrionExperienceAnalyticsHelper> jVar2, j<OrionTipBoardCardColorsHelper> jVar3, j<OrionActionItemAccessibilityHelper> jVar4, j<OrionExperienceProductStringHelper> jVar5, j<CustomAssetColorHelper> jVar6, j<OrionBookedExperienceAnalyticsHelper> jVar7, j<OrionHubExperienceModalNavigationHelper> jVar8, j<OrionMultiVQDeepLinkExceptionHelper> jVar9) {
        return new OrionVQPreExistingViewHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static OrionVQPreExistingViewHelper newInstance(x xVar, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, OrionExperienceProductStringHelper orionExperienceProductStringHelper, CustomAssetColorHelper customAssetColorHelper, OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper, OrionMultiVQDeepLinkExceptionHelper orionMultiVQDeepLinkExceptionHelper) {
        return new OrionVQPreExistingViewHelper(xVar, orionExperienceAnalyticsHelper, orionTipBoardCardColorsHelper, orionActionItemAccessibilityHelper, orionExperienceProductStringHelper, customAssetColorHelper, orionBookedExperienceAnalyticsHelper, orionHubExperienceModalNavigationHelper, orionMultiVQDeepLinkExceptionHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVQPreExistingViewHelper m299get() {
        return newInstance((x) this.timeProvider.get(), (OrionExperienceAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionTipBoardCardColorsHelper) this.colorsHelperProvider.get(), (OrionActionItemAccessibilityHelper) this.actionItemAccessibilityHelperProvider.get(), (OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (CustomAssetColorHelper) this.customProductIconHelperProvider.get(), (OrionBookedExperienceAnalyticsHelper) this.orionBookedExperienceAnalyticsHelperProvider.get(), (OrionHubExperienceModalNavigationHelper) this.hubNavigationHelperProvider.get(), (OrionMultiVQDeepLinkExceptionHelper) this.multiVqExceptionHelperProvider.get());
    }
}
