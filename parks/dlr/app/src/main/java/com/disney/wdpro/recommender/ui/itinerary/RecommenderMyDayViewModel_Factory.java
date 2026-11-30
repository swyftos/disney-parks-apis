package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentRepository;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCacheImpl;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderDayOfArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderLLBundleBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPreArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPremierPassBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderReminderRepository;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderFormatReminderDeeplinkUseCase;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetGenieDayDataUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderClearLLBundleBannerInteractionsUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderHideLLBundleBannerUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderClearRAInteractionsUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderHideRAUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.ui.common.factory.RecommenderUIStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderMyDayStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.recommender.ui.itinerary.reporting.RecommenderItineraryNewRelicReporter;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderMyDayViewModel_Factory implements tk0.e<RecommenderMyDayViewModel> {
    private final tk0.j<RecommenderClearLLBundleBannerInteractionsUseCase> clearLLBundleBannerInteractionsUseCaseProvider;
    private final tk0.j<RecommenderClearRAInteractionsUseCase> clearRAInteractionsUseCaseProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<RecommenderDayOfArrivalReminderCardAnalyticsHelper> dayOfArrivalReminderCardAnalyticsHelperProvider;
    private final tk0.j<yn.m> facilityStatusRepositoryProvider;
    private final tk0.j<RecommenderFormatReminderDeeplinkUseCase> formatReminderDeeplinkProvider;
    private final tk0.j<RecommenderGetGenieDayDataUseCase> getGenieDayDataUseCaseProvider;
    private final tk0.j<GlobalAnalytics> globalAnalyticsProvider;
    private final tk0.j<RecommenderIsLLBundleBannerVisibleUseCase> isLLBundleBannerVisibleUseCaseProvider;
    private final tk0.j<RecommenderIsRAVisibleUseCase> isRAVisibleUseCaseProvider;
    private final tk0.j<String> localizedTodayLabelProvider;
    private final tk0.j<RecommenderItineraryNewRelicReporter> newRelicReporterProvider;
    private final tk0.j<RecommenderPlanDataRepository> planDataRepositoryProvider;
    private final tk0.j<RecommenderPreArrivalReminderCardAnalyticsHelper> preArrivalReminderCardAnalyticsHelperProvider;
    private final tk0.j<RecommenderLLBundleBannerAnalyticsHelper> recommenderBundleBannerAnalyticsHelperProvider;
    private final tk0.j<RecommenderLLBundleBannerContentRepository> recommenderBundleBannerContentRepositoryProvider;
    private final tk0.j<RecommenderPremierBannerContentRepository> recommenderPremierBannerContentRepositoryProvider;
    private final tk0.j<RecommenderPremierPassBannerAnalyticsHelper> recommenderPremierPassBannerAnalyticsHelperProvider;
    private final tk0.j<RecommenderRACardAnalyticsHelper> recommenderRACardAnalyticsHelperProvider;
    private final tk0.j<RecommenderRAContentRepository> recommenderRAContentRepositoryProvider;
    private final tk0.j<RecommenderReminderCardContentRepository> recommenderReminderCardContentRepositoryProvider;
    private final tk0.j<RecommenderReminderRepository> recommenderReminderRepositoryProvider;
    private final tk0.j<RecommenderHideLLBundleBannerUseCase> saveHideLLBundleBannerUseCaseProvider;
    private final tk0.j<RecommenderHideRAUseCase> saveHideRAUseCaseProvider;
    private final tk0.j<RecommenderOnboardingPassthroughParamsCacheImpl> sharedPassthroughParamsProvider;
    private final tk0.j<RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState>> stateFactoryProvider;
    private final tk0.j<x> timeProvider;

    private RecommenderMyDayViewModel_Factory(tk0.j<RecommenderGetGenieDayDataUseCase> jVar, tk0.j<RecommenderReminderCardContentRepository> jVar2, tk0.j<RecommenderHideRAUseCase> jVar3, tk0.j<RecommenderClearRAInteractionsUseCase> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<RecommenderOnboardingPassthroughParamsCacheImpl> jVar6, tk0.j<RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState>> jVar7, tk0.j<RecommenderFormatReminderDeeplinkUseCase> jVar8, tk0.j<RecommenderDayOfArrivalReminderCardAnalyticsHelper> jVar9, tk0.j<RecommenderPreArrivalReminderCardAnalyticsHelper> jVar10, tk0.j<RecommenderItineraryNewRelicReporter> jVar11, tk0.j<RecommenderRACardAnalyticsHelper> jVar12, tk0.j<RecommenderIsRAVisibleUseCase> jVar13, tk0.j<RecommenderRAContentRepository> jVar14, tk0.j<RecommenderReminderRepository> jVar15, tk0.j<RecommenderLLBundleBannerContentRepository> jVar16, tk0.j<GlobalAnalytics> jVar17, tk0.j<DateTimeUtils> jVar18, tk0.j<x> jVar19, tk0.j<yn.m> jVar20, tk0.j<RecommenderHideLLBundleBannerUseCase> jVar21, tk0.j<RecommenderIsLLBundleBannerVisibleUseCase> jVar22, tk0.j<RecommenderClearLLBundleBannerInteractionsUseCase> jVar23, tk0.j<RecommenderPremierBannerContentRepository> jVar24, tk0.j<RecommenderPremierPassBannerAnalyticsHelper> jVar25, tk0.j<RecommenderLLBundleBannerAnalyticsHelper> jVar26, tk0.j<RecommenderPlanDataRepository> jVar27, tk0.j<String> jVar28) {
        this.getGenieDayDataUseCaseProvider = jVar;
        this.recommenderReminderCardContentRepositoryProvider = jVar2;
        this.saveHideRAUseCaseProvider = jVar3;
        this.clearRAInteractionsUseCaseProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.sharedPassthroughParamsProvider = jVar6;
        this.stateFactoryProvider = jVar7;
        this.formatReminderDeeplinkProvider = jVar8;
        this.dayOfArrivalReminderCardAnalyticsHelperProvider = jVar9;
        this.preArrivalReminderCardAnalyticsHelperProvider = jVar10;
        this.newRelicReporterProvider = jVar11;
        this.recommenderRACardAnalyticsHelperProvider = jVar12;
        this.isRAVisibleUseCaseProvider = jVar13;
        this.recommenderRAContentRepositoryProvider = jVar14;
        this.recommenderReminderRepositoryProvider = jVar15;
        this.recommenderBundleBannerContentRepositoryProvider = jVar16;
        this.globalAnalyticsProvider = jVar17;
        this.dateTimeUtilsProvider = jVar18;
        this.timeProvider = jVar19;
        this.facilityStatusRepositoryProvider = jVar20;
        this.saveHideLLBundleBannerUseCaseProvider = jVar21;
        this.isLLBundleBannerVisibleUseCaseProvider = jVar22;
        this.clearLLBundleBannerInteractionsUseCaseProvider = jVar23;
        this.recommenderPremierBannerContentRepositoryProvider = jVar24;
        this.recommenderPremierPassBannerAnalyticsHelperProvider = jVar25;
        this.recommenderBundleBannerAnalyticsHelperProvider = jVar26;
        this.planDataRepositoryProvider = jVar27;
        this.localizedTodayLabelProvider = jVar28;
    }

    public static RecommenderMyDayViewModel_Factory create(tk0.j<RecommenderGetGenieDayDataUseCase> jVar, tk0.j<RecommenderReminderCardContentRepository> jVar2, tk0.j<RecommenderHideRAUseCase> jVar3, tk0.j<RecommenderClearRAInteractionsUseCase> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<RecommenderOnboardingPassthroughParamsCacheImpl> jVar6, tk0.j<RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState>> jVar7, tk0.j<RecommenderFormatReminderDeeplinkUseCase> jVar8, tk0.j<RecommenderDayOfArrivalReminderCardAnalyticsHelper> jVar9, tk0.j<RecommenderPreArrivalReminderCardAnalyticsHelper> jVar10, tk0.j<RecommenderItineraryNewRelicReporter> jVar11, tk0.j<RecommenderRACardAnalyticsHelper> jVar12, tk0.j<RecommenderIsRAVisibleUseCase> jVar13, tk0.j<RecommenderRAContentRepository> jVar14, tk0.j<RecommenderReminderRepository> jVar15, tk0.j<RecommenderLLBundleBannerContentRepository> jVar16, tk0.j<GlobalAnalytics> jVar17, tk0.j<DateTimeUtils> jVar18, tk0.j<x> jVar19, tk0.j<yn.m> jVar20, tk0.j<RecommenderHideLLBundleBannerUseCase> jVar21, tk0.j<RecommenderIsLLBundleBannerVisibleUseCase> jVar22, tk0.j<RecommenderClearLLBundleBannerInteractionsUseCase> jVar23, tk0.j<RecommenderPremierBannerContentRepository> jVar24, tk0.j<RecommenderPremierPassBannerAnalyticsHelper> jVar25, tk0.j<RecommenderLLBundleBannerAnalyticsHelper> jVar26, tk0.j<RecommenderPlanDataRepository> jVar27, tk0.j<String> jVar28) {
        return new RecommenderMyDayViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28);
    }

    public static RecommenderMyDayViewModel newInstance(RecommenderGetGenieDayDataUseCase recommenderGetGenieDayDataUseCase, RecommenderReminderCardContentRepository recommenderReminderCardContentRepository, RecommenderHideRAUseCase recommenderHideRAUseCase, RecommenderClearRAInteractionsUseCase recommenderClearRAInteractionsUseCase, com.disney.wdpro.analytics.o oVar, RecommenderOnboardingPassthroughParamsCacheImpl recommenderOnboardingPassthroughParamsCacheImpl, RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState> recommenderUIStateFactory, RecommenderFormatReminderDeeplinkUseCase recommenderFormatReminderDeeplinkUseCase, RecommenderDayOfArrivalReminderCardAnalyticsHelper recommenderDayOfArrivalReminderCardAnalyticsHelper, RecommenderPreArrivalReminderCardAnalyticsHelper recommenderPreArrivalReminderCardAnalyticsHelper, RecommenderItineraryNewRelicReporter recommenderItineraryNewRelicReporter, RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper, RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase, RecommenderRAContentRepository recommenderRAContentRepository, RecommenderReminderRepository recommenderReminderRepository, RecommenderLLBundleBannerContentRepository recommenderLLBundleBannerContentRepository, GlobalAnalytics globalAnalytics, DateTimeUtils dateTimeUtils, x xVar, yn.m mVar, RecommenderHideLLBundleBannerUseCase recommenderHideLLBundleBannerUseCase, RecommenderIsLLBundleBannerVisibleUseCase recommenderIsLLBundleBannerVisibleUseCase, RecommenderClearLLBundleBannerInteractionsUseCase recommenderClearLLBundleBannerInteractionsUseCase, RecommenderPremierBannerContentRepository recommenderPremierBannerContentRepository, RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper, RecommenderLLBundleBannerAnalyticsHelper recommenderLLBundleBannerAnalyticsHelper, RecommenderPlanDataRepository recommenderPlanDataRepository, Provider<String> provider) {
        return new RecommenderMyDayViewModel(recommenderGetGenieDayDataUseCase, recommenderReminderCardContentRepository, recommenderHideRAUseCase, recommenderClearRAInteractionsUseCase, oVar, recommenderOnboardingPassthroughParamsCacheImpl, recommenderUIStateFactory, recommenderFormatReminderDeeplinkUseCase, recommenderDayOfArrivalReminderCardAnalyticsHelper, recommenderPreArrivalReminderCardAnalyticsHelper, recommenderItineraryNewRelicReporter, recommenderRACardAnalyticsHelper, recommenderIsRAVisibleUseCase, recommenderRAContentRepository, recommenderReminderRepository, recommenderLLBundleBannerContentRepository, globalAnalytics, dateTimeUtils, xVar, mVar, recommenderHideLLBundleBannerUseCase, recommenderIsLLBundleBannerVisibleUseCase, recommenderClearLLBundleBannerInteractionsUseCase, recommenderPremierBannerContentRepository, recommenderPremierPassBannerAnalyticsHelper, recommenderLLBundleBannerAnalyticsHelper, recommenderPlanDataRepository, provider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayViewModel m52get() {
        return newInstance((RecommenderGetGenieDayDataUseCase) this.getGenieDayDataUseCaseProvider.get(), (RecommenderReminderCardContentRepository) this.recommenderReminderCardContentRepositoryProvider.get(), (RecommenderHideRAUseCase) this.saveHideRAUseCaseProvider.get(), (RecommenderClearRAInteractionsUseCase) this.clearRAInteractionsUseCaseProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (RecommenderOnboardingPassthroughParamsCacheImpl) this.sharedPassthroughParamsProvider.get(), (RecommenderUIStateFactory) this.stateFactoryProvider.get(), (RecommenderFormatReminderDeeplinkUseCase) this.formatReminderDeeplinkProvider.get(), (RecommenderDayOfArrivalReminderCardAnalyticsHelper) this.dayOfArrivalReminderCardAnalyticsHelperProvider.get(), (RecommenderPreArrivalReminderCardAnalyticsHelper) this.preArrivalReminderCardAnalyticsHelperProvider.get(), (RecommenderItineraryNewRelicReporter) this.newRelicReporterProvider.get(), (RecommenderRACardAnalyticsHelper) this.recommenderRACardAnalyticsHelperProvider.get(), (RecommenderIsRAVisibleUseCase) this.isRAVisibleUseCaseProvider.get(), (RecommenderRAContentRepository) this.recommenderRAContentRepositoryProvider.get(), (RecommenderReminderRepository) this.recommenderReminderRepositoryProvider.get(), (RecommenderLLBundleBannerContentRepository) this.recommenderBundleBannerContentRepositoryProvider.get(), (GlobalAnalytics) this.globalAnalyticsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get(), (yn.m) this.facilityStatusRepositoryProvider.get(), (RecommenderHideLLBundleBannerUseCase) this.saveHideLLBundleBannerUseCaseProvider.get(), (RecommenderIsLLBundleBannerVisibleUseCase) this.isLLBundleBannerVisibleUseCaseProvider.get(), (RecommenderClearLLBundleBannerInteractionsUseCase) this.clearLLBundleBannerInteractionsUseCaseProvider.get(), (RecommenderPremierBannerContentRepository) this.recommenderPremierBannerContentRepositoryProvider.get(), (RecommenderPremierPassBannerAnalyticsHelper) this.recommenderPremierPassBannerAnalyticsHelperProvider.get(), (RecommenderLLBundleBannerAnalyticsHelper) this.recommenderBundleBannerAnalyticsHelperProvider.get(), (RecommenderPlanDataRepository) this.planDataRepositoryProvider.get(), this.localizedTodayLabelProvider);
    }
}
