package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionVQNotPreExistingAvailableViewHelper_Factory implements e<OrionVQNotPreExistingAvailableViewHelper> {
    private final j<OrionActionItemAccessibilityHelper> actionItemAccessibilityHelperProvider;
    private final j<OrionExperienceAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionTipBoardCardColorsHelper> colorsHelperProvider;
    private final j<CustomAssetColorHelper> customProductIconHelperProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private OrionVQNotPreExistingAvailableViewHelper_Factory(j<x> jVar, j<OrionExperienceAnalyticsHelper> jVar2, j<OrionTipBoardCardColorsHelper> jVar3, j<OrionActionItemAccessibilityHelper> jVar4, j<OrionExperienceProductStringHelper> jVar5, j<CustomAssetColorHelper> jVar6) {
        this.timeProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.colorsHelperProvider = jVar3;
        this.actionItemAccessibilityHelperProvider = jVar4;
        this.productStringHelperProvider = jVar5;
        this.customProductIconHelperProvider = jVar6;
    }

    public static OrionVQNotPreExistingAvailableViewHelper_Factory create(j<x> jVar, j<OrionExperienceAnalyticsHelper> jVar2, j<OrionTipBoardCardColorsHelper> jVar3, j<OrionActionItemAccessibilityHelper> jVar4, j<OrionExperienceProductStringHelper> jVar5, j<CustomAssetColorHelper> jVar6) {
        return new OrionVQNotPreExistingAvailableViewHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionVQNotPreExistingAvailableViewHelper newInstance(x xVar, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, OrionExperienceProductStringHelper orionExperienceProductStringHelper, CustomAssetColorHelper customAssetColorHelper) {
        return new OrionVQNotPreExistingAvailableViewHelper(xVar, orionExperienceAnalyticsHelper, orionTipBoardCardColorsHelper, orionActionItemAccessibilityHelper, orionExperienceProductStringHelper, customAssetColorHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVQNotPreExistingAvailableViewHelper m298get() {
        return newInstance((x) this.timeProvider.get(), (OrionExperienceAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionTipBoardCardColorsHelper) this.colorsHelperProvider.get(), (OrionActionItemAccessibilityHelper) this.actionItemAccessibilityHelperProvider.get(), (OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (CustomAssetColorHelper) this.customProductIconHelperProvider.get());
    }
}
