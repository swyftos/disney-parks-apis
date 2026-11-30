package com.disney.wdpro.ma.orion.ui.experiences.helper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardCardColorsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceToComposeUIModelFlexActionViewHelper_Factory implements e<OrionExperienceToComposeUIModelFlexActionViewHelper> {
    private final j<OrionActionItemAccessibilityHelper> actionItemAccessibilityHelperProvider;
    private final j<OrionExperienceAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionTipBoardCardColorsHelper> colorsHelperProvider;
    private final j<CustomAssetColorHelper> customProductIconHelperProvider;
    private final j<OrionFacilityConsumableDataSource> facilityConsumableDataSourceProvider;
    private final j<OrionHubExperienceModalNavigationHelper> hubNavigationHelperProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<OrionBookedExperienceAnalyticsHelper> orionBookedExperienceAnalyticsHelperProvider;
    private final j<OrionExperiencesNavOutputs> orionExperiencesNavOutputsProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private OrionExperienceToComposeUIModelFlexActionViewHelper_Factory(j<OrionTipBoardCardColorsHelper> jVar, j<OrionActionItemAccessibilityHelper> jVar2, j<OrionExperiencesNavOutputs> jVar3, j<OrionHubExperienceModalNavigationHelper> jVar4, j<CustomAssetColorHelper> jVar5, j<OrionBookedExperienceAnalyticsHelper> jVar6, j<MAParkAppConfiguration> jVar7, j<x> jVar8, j<OrionExperienceProductStringHelper> jVar9, j<OrionExperienceAnalyticsHelper> jVar10, j<OrionFacilityConsumableDataSource> jVar11) {
        this.colorsHelperProvider = jVar;
        this.actionItemAccessibilityHelperProvider = jVar2;
        this.orionExperiencesNavOutputsProvider = jVar3;
        this.hubNavigationHelperProvider = jVar4;
        this.customProductIconHelperProvider = jVar5;
        this.orionBookedExperienceAnalyticsHelperProvider = jVar6;
        this.maParkAppConfigurationProvider = jVar7;
        this.timeProvider = jVar8;
        this.productStringHelperProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
        this.facilityConsumableDataSourceProvider = jVar11;
    }

    public static OrionExperienceToComposeUIModelFlexActionViewHelper_Factory create(j<OrionTipBoardCardColorsHelper> jVar, j<OrionActionItemAccessibilityHelper> jVar2, j<OrionExperiencesNavOutputs> jVar3, j<OrionHubExperienceModalNavigationHelper> jVar4, j<CustomAssetColorHelper> jVar5, j<OrionBookedExperienceAnalyticsHelper> jVar6, j<MAParkAppConfiguration> jVar7, j<x> jVar8, j<OrionExperienceProductStringHelper> jVar9, j<OrionExperienceAnalyticsHelper> jVar10, j<OrionFacilityConsumableDataSource> jVar11) {
        return new OrionExperienceToComposeUIModelFlexActionViewHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static OrionExperienceToComposeUIModelFlexActionViewHelper newInstance(OrionTipBoardCardColorsHelper orionTipBoardCardColorsHelper, OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, OrionExperiencesNavOutputs orionExperiencesNavOutputs, OrionHubExperienceModalNavigationHelper orionHubExperienceModalNavigationHelper, CustomAssetColorHelper customAssetColorHelper, OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, MAParkAppConfiguration mAParkAppConfiguration, x xVar, OrionExperienceProductStringHelper orionExperienceProductStringHelper, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        return new OrionExperienceToComposeUIModelFlexActionViewHelper(orionTipBoardCardColorsHelper, orionActionItemAccessibilityHelper, orionExperiencesNavOutputs, orionHubExperienceModalNavigationHelper, customAssetColorHelper, orionBookedExperienceAnalyticsHelper, mAParkAppConfiguration, xVar, orionExperienceProductStringHelper, orionExperienceAnalyticsHelper, orionFacilityConsumableDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceToComposeUIModelFlexActionViewHelper m295get() {
        return newInstance((OrionTipBoardCardColorsHelper) this.colorsHelperProvider.get(), (OrionActionItemAccessibilityHelper) this.actionItemAccessibilityHelperProvider.get(), (OrionExperiencesNavOutputs) this.orionExperiencesNavOutputsProvider.get(), (OrionHubExperienceModalNavigationHelper) this.hubNavigationHelperProvider.get(), (CustomAssetColorHelper) this.customProductIconHelperProvider.get(), (OrionBookedExperienceAnalyticsHelper) this.orionBookedExperienceAnalyticsHelperProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get(), (x) this.timeProvider.get(), (OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (OrionExperienceAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionFacilityConsumableDataSource) this.facilityConsumableDataSourceProvider.get());
    }
}
