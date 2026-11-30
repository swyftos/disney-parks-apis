package com.disney.wdpro.mmdp.landing.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingContentRepository;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.landing.LandingNavigator;
import com.disney.wdpro.mmdp.landing.adapter.MmdpLandingViewTypeFactory;
import com.disney.wdpro.mmdp.landing.analytics.MmdpLandingAnalyticsHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingViewModel_Factory implements tk0.e<MmdpLandingViewModel> {
    private final j<MmdpLandingAnalyticsHelper> analyticsHelperProvider;
    private final j<MmdpDynamicData<MmdpCMSDocument>> cmsDynamicDataProvider;
    private final j<o> crashHelperProvider;
    private final j<MmdpIsDigitalPassEnabledForAppVersionUseCase> getDigitalPassEnabledForAppVersionProvider;
    private final j<MmdpGetNfcStateUseCase> getNfcStateProvider;
    private final j<MmdpLandingContentRepository> landingContentRepositoryProvider;
    private final j<MmdpLandingViewTypeFactory> landingViewTypeFactoryProvider;
    private final j<LandingNavigator> navigateActionsProvider;
    private final j<ScreenNavigationHelper> navigationHelperProvider;

    private MmdpLandingViewModel_Factory(j<MmdpLandingContentRepository> jVar, j<LandingNavigator> jVar2, j<MmdpLandingViewTypeFactory> jVar3, j<MmdpLandingAnalyticsHelper> jVar4, j<ScreenNavigationHelper> jVar5, j<MmdpDynamicData<MmdpCMSDocument>> jVar6, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar7, j<o> jVar8, j<MmdpGetNfcStateUseCase> jVar9) {
        this.landingContentRepositoryProvider = jVar;
        this.navigateActionsProvider = jVar2;
        this.landingViewTypeFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.navigationHelperProvider = jVar5;
        this.cmsDynamicDataProvider = jVar6;
        this.getDigitalPassEnabledForAppVersionProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.getNfcStateProvider = jVar9;
    }

    public static MmdpLandingViewModel_Factory create(j<MmdpLandingContentRepository> jVar, j<LandingNavigator> jVar2, j<MmdpLandingViewTypeFactory> jVar3, j<MmdpLandingAnalyticsHelper> jVar4, j<ScreenNavigationHelper> jVar5, j<MmdpDynamicData<MmdpCMSDocument>> jVar6, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar7, j<o> jVar8, j<MmdpGetNfcStateUseCase> jVar9) {
        return new MmdpLandingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static MmdpLandingViewModel newInstance(MmdpLandingContentRepository mmdpLandingContentRepository, LandingNavigator landingNavigator, MmdpLandingViewTypeFactory mmdpLandingViewTypeFactory, MmdpLandingAnalyticsHelper mmdpLandingAnalyticsHelper, ScreenNavigationHelper screenNavigationHelper, MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, o oVar, MmdpGetNfcStateUseCase mmdpGetNfcStateUseCase) {
        return new MmdpLandingViewModel(mmdpLandingContentRepository, landingNavigator, mmdpLandingViewTypeFactory, mmdpLandingAnalyticsHelper, screenNavigationHelper, mmdpDynamicData, mmdpIsDigitalPassEnabledForAppVersionUseCase, oVar, mmdpGetNfcStateUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingViewModel m204get() {
        return newInstance((MmdpLandingContentRepository) this.landingContentRepositoryProvider.get(), (LandingNavigator) this.navigateActionsProvider.get(), (MmdpLandingViewTypeFactory) this.landingViewTypeFactoryProvider.get(), (MmdpLandingAnalyticsHelper) this.analyticsHelperProvider.get(), (ScreenNavigationHelper) this.navigationHelperProvider.get(), (MmdpDynamicData) this.cmsDynamicDataProvider.get(), (MmdpIsDigitalPassEnabledForAppVersionUseCase) this.getDigitalPassEnabledForAppVersionProvider.get(), (o) this.crashHelperProvider.get(), (MmdpGetNfcStateUseCase) this.getNfcStateProvider.get());
    }
}
