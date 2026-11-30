package com.disney.wdpro.ma.orion.ui.genie_intro.v2;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCase;
import com.disney.wdpro.ma.orion.ui.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.OrionGenieIntroAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionExternalDeepLinkNavigator;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionGeniePlusV2IntroNavOutputs;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroViewModel_Factory implements tk0.e<OrionGeniePlusV2IntroViewModel> {
    private final tk0.j<OrionGenieIntroAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<OrionGeniePlusIntroScreenContentRepositoryV2> contentRepositoryProvider;
    private final tk0.j<OrionEligibleExperiencesScreenNavigator> eligibleExperiencesScreenNavigatorProvider;
    private final tk0.j<OrionExternalDeepLinkNavigator> externalDeepLinkNavigatorProvider;
    private final tk0.j<OrionGeniePlusAvailabilityUseCase> geniePlusAvailabilityUseCaseProvider;
    private final tk0.j<OrionGeniePlusAvailableDatesUseCase> geniePlusAvailableDatesUseCaseProvider;
    private final tk0.j<OrionGeniePlusV2IntroNavOutputs> introNavOutputsProvider;
    private final tk0.j<OrionLegalDetailsScreenV2Navigator> legalNavigatorProvider;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final tk0.j<CustomAssetColorHelper> peptasiaAssetHelperProvider;
    private final tk0.j<x> timeProvider;

    private OrionGeniePlusV2IntroViewModel_Factory(tk0.j<x> jVar, tk0.j<OrionGenieIntroAnalyticsHelper> jVar2, tk0.j<OrionGeniePlusIntroScreenContentRepositoryV2> jVar3, tk0.j<OrionGeniePlusV2IntroNavOutputs> jVar4, tk0.j<MAParkAppConfiguration> jVar5, tk0.j<OrionGeniePlusAvailableDatesUseCase> jVar6, tk0.j<OrionGeniePlusAvailabilityUseCase> jVar7, tk0.j<OrionEligibleExperiencesScreenNavigator> jVar8, tk0.j<OrionLegalDetailsScreenV2Navigator> jVar9, tk0.j<CustomAssetColorHelper> jVar10, tk0.j<OrionExternalDeepLinkNavigator> jVar11) {
        this.timeProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.contentRepositoryProvider = jVar3;
        this.introNavOutputsProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
        this.geniePlusAvailableDatesUseCaseProvider = jVar6;
        this.geniePlusAvailabilityUseCaseProvider = jVar7;
        this.eligibleExperiencesScreenNavigatorProvider = jVar8;
        this.legalNavigatorProvider = jVar9;
        this.peptasiaAssetHelperProvider = jVar10;
        this.externalDeepLinkNavigatorProvider = jVar11;
    }

    public static OrionGeniePlusV2IntroViewModel_Factory create(tk0.j<x> jVar, tk0.j<OrionGenieIntroAnalyticsHelper> jVar2, tk0.j<OrionGeniePlusIntroScreenContentRepositoryV2> jVar3, tk0.j<OrionGeniePlusV2IntroNavOutputs> jVar4, tk0.j<MAParkAppConfiguration> jVar5, tk0.j<OrionGeniePlusAvailableDatesUseCase> jVar6, tk0.j<OrionGeniePlusAvailabilityUseCase> jVar7, tk0.j<OrionEligibleExperiencesScreenNavigator> jVar8, tk0.j<OrionLegalDetailsScreenV2Navigator> jVar9, tk0.j<CustomAssetColorHelper> jVar10, tk0.j<OrionExternalDeepLinkNavigator> jVar11) {
        return new OrionGeniePlusV2IntroViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static OrionGeniePlusV2IntroViewModel newInstance(x xVar, OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper, OrionGeniePlusIntroScreenContentRepositoryV2 orionGeniePlusIntroScreenContentRepositoryV2, OrionGeniePlusV2IntroNavOutputs orionGeniePlusV2IntroNavOutputs, MAParkAppConfiguration mAParkAppConfiguration, OrionGeniePlusAvailableDatesUseCase orionGeniePlusAvailableDatesUseCase, OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase, OrionEligibleExperiencesScreenNavigator orionEligibleExperiencesScreenNavigator, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, CustomAssetColorHelper customAssetColorHelper, OrionExternalDeepLinkNavigator orionExternalDeepLinkNavigator) {
        return new OrionGeniePlusV2IntroViewModel(xVar, orionGenieIntroAnalyticsHelper, orionGeniePlusIntroScreenContentRepositoryV2, orionGeniePlusV2IntroNavOutputs, mAParkAppConfiguration, orionGeniePlusAvailableDatesUseCase, orionGeniePlusAvailabilityUseCase, orionEligibleExperiencesScreenNavigator, orionLegalDetailsScreenV2Navigator, customAssetColorHelper, orionExternalDeepLinkNavigator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2IntroViewModel m421get() {
        return newInstance((x) this.timeProvider.get(), (OrionGenieIntroAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionGeniePlusIntroScreenContentRepositoryV2) this.contentRepositoryProvider.get(), (OrionGeniePlusV2IntroNavOutputs) this.introNavOutputsProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (OrionGeniePlusAvailableDatesUseCase) this.geniePlusAvailableDatesUseCaseProvider.get(), (OrionGeniePlusAvailabilityUseCase) this.geniePlusAvailabilityUseCaseProvider.get(), (OrionEligibleExperiencesScreenNavigator) this.eligibleExperiencesScreenNavigatorProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalNavigatorProvider.get(), (CustomAssetColorHelper) this.peptasiaAssetHelperProvider.get(), (OrionExternalDeepLinkNavigator) this.externalDeepLinkNavigatorProvider.get());
    }
}
