package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.analytics.ConfirmationScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvoker;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilder;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchasePresenterImpl_Factory implements tk0.e<ReviewAndPurchasePresenterImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<ConfirmationScreenAnalyticsManager> confirmationScreenAnalyticsManagerProvider;
    private final tk0.j<String> destinationCodeProvider;
    private final tk0.j<DinePlanApplicabilityAsyncInvoker> dinePlanApplicabilityAsyncInvokerProvider;
    private final tk0.j<MobileOrderOrderSummaryEventRecorder> eventRecorderProvider;
    private final tk0.j<InventoryCheckUseCase> inventoryCheckProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final tk0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final tk0.j<MobileOrderManager> mobileOrderManagerProvider;
    private final tk0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final tk0.j<OppConfiguration> oppConfigurationProvider;
    private final tk0.j<OppCrashHelper> oppCrashHelperProvider;
    private final tk0.j<OppOrderNotificationBuilder> oppOrderNotificationBuilderProvider;
    private final tk0.j<OppTimeFormatter> oppTimeFormatterProvider;
    private final tk0.j<OppTrustDefenderManager> oppTrustDefenderManagerProvider;
    private final tk0.j<OppProfileManager> profileManagerProvider;
    private final tk0.j<ReviewAndPurchaseRecyclerModelBuilder> recyclerModelBuilderProvider;
    private final tk0.j<SipAndSavorConfigRepository> sipAndSavorConfigRepositoryProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<MobileOrderVnEventRecorder> vnParsingEventRecorderProvider;
    private final tk0.j<WasabiFoodPodAnalyticsUseCase> wasabiFoodPodAnalyticsUseCaseProvider;

    private ReviewAndPurchasePresenterImpl_Factory(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<MobileOrderLiveConfigurations> jVar3, tk0.j<OppProfileManager> jVar4, tk0.j<MobileOrderManager> jVar5, tk0.j<OppAnalyticsHelper> jVar6, tk0.j<ConfirmationScreenAnalyticsManager> jVar7, tk0.j<x> jVar8, tk0.j<com.disney.wdpro.commons.monitor.l> jVar9, tk0.j<OppTimeFormatter> jVar10, tk0.j<OppCrashHelper> jVar11, tk0.j<OppConfiguration> jVar12, tk0.j<OppOrderNotificationBuilder> jVar13, tk0.j<OppTrustDefenderManager> jVar14, tk0.j<String> jVar15, tk0.j<MobileOrderVnEventRecorder> jVar16, tk0.j<MobileOrderCopyProvider> jVar17, tk0.j<ReviewAndPurchaseRecyclerModelBuilder> jVar18, tk0.j<SipAndSavorConfigRepository> jVar19, tk0.j<MobileOrderOrderSummaryEventRecorder> jVar20, tk0.j<InventoryCheckUseCase> jVar21, tk0.j<DinePlanApplicabilityAsyncInvoker> jVar22, tk0.j<WasabiFoodPodAnalyticsUseCase> jVar23) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileOrderLiveConfigurationsProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.mobileOrderManagerProvider = jVar5;
        this.oppAnalyticsHelperProvider = jVar6;
        this.confirmationScreenAnalyticsManagerProvider = jVar7;
        this.timeProvider = jVar8;
        this.locationMonitorProvider = jVar9;
        this.oppTimeFormatterProvider = jVar10;
        this.oppCrashHelperProvider = jVar11;
        this.oppConfigurationProvider = jVar12;
        this.oppOrderNotificationBuilderProvider = jVar13;
        this.oppTrustDefenderManagerProvider = jVar14;
        this.destinationCodeProvider = jVar15;
        this.vnParsingEventRecorderProvider = jVar16;
        this.mobileOrderCopyProvider = jVar17;
        this.recyclerModelBuilderProvider = jVar18;
        this.sipAndSavorConfigRepositoryProvider = jVar19;
        this.eventRecorderProvider = jVar20;
        this.inventoryCheckProvider = jVar21;
        this.dinePlanApplicabilityAsyncInvokerProvider = jVar22;
        this.wasabiFoodPodAnalyticsUseCaseProvider = jVar23;
    }

    public static ReviewAndPurchasePresenterImpl_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<MobileOrderLiveConfigurations> jVar3, tk0.j<OppProfileManager> jVar4, tk0.j<MobileOrderManager> jVar5, tk0.j<OppAnalyticsHelper> jVar6, tk0.j<ConfirmationScreenAnalyticsManager> jVar7, tk0.j<x> jVar8, tk0.j<com.disney.wdpro.commons.monitor.l> jVar9, tk0.j<OppTimeFormatter> jVar10, tk0.j<OppCrashHelper> jVar11, tk0.j<OppConfiguration> jVar12, tk0.j<OppOrderNotificationBuilder> jVar13, tk0.j<OppTrustDefenderManager> jVar14, tk0.j<String> jVar15, tk0.j<MobileOrderVnEventRecorder> jVar16, tk0.j<MobileOrderCopyProvider> jVar17, tk0.j<ReviewAndPurchaseRecyclerModelBuilder> jVar18, tk0.j<SipAndSavorConfigRepository> jVar19, tk0.j<MobileOrderOrderSummaryEventRecorder> jVar20, tk0.j<InventoryCheckUseCase> jVar21, tk0.j<DinePlanApplicabilityAsyncInvoker> jVar22, tk0.j<WasabiFoodPodAnalyticsUseCase> jVar23) {
        return new ReviewAndPurchasePresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23);
    }

    public static ReviewAndPurchasePresenterImpl newInstance(StickyEventBus stickyEventBus, com.disney.wdpro.httpclient.authentication.f fVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppProfileManager oppProfileManager, MobileOrderManager mobileOrderManager, OppAnalyticsHelper oppAnalyticsHelper, ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager, x xVar, com.disney.wdpro.commons.monitor.l lVar, OppTimeFormatter oppTimeFormatter, OppCrashHelper oppCrashHelper, OppConfiguration oppConfiguration, OppOrderNotificationBuilder oppOrderNotificationBuilder, OppTrustDefenderManager oppTrustDefenderManager, String str, MobileOrderVnEventRecorder mobileOrderVnEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, ReviewAndPurchaseRecyclerModelBuilder reviewAndPurchaseRecyclerModelBuilder, SipAndSavorConfigRepository sipAndSavorConfigRepository, MobileOrderOrderSummaryEventRecorder mobileOrderOrderSummaryEventRecorder, InventoryCheckUseCase inventoryCheckUseCase, DinePlanApplicabilityAsyncInvoker dinePlanApplicabilityAsyncInvoker, WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase) {
        return new ReviewAndPurchasePresenterImpl(stickyEventBus, fVar, mobileOrderLiveConfigurations, oppProfileManager, mobileOrderManager, oppAnalyticsHelper, confirmationScreenAnalyticsManager, xVar, lVar, oppTimeFormatter, oppCrashHelper, oppConfiguration, oppOrderNotificationBuilder, oppTrustDefenderManager, str, mobileOrderVnEventRecorder, mobileOrderCopyProvider, reviewAndPurchaseRecyclerModelBuilder, sipAndSavorConfigRepository, mobileOrderOrderSummaryEventRecorder, inventoryCheckUseCase, dinePlanApplicabilityAsyncInvoker, wasabiFoodPodAnalyticsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchasePresenterImpl m375get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppProfileManager) this.profileManagerProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (ConfirmationScreenAnalyticsManager) this.confirmationScreenAnalyticsManagerProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (OppOrderNotificationBuilder) this.oppOrderNotificationBuilderProvider.get(), (OppTrustDefenderManager) this.oppTrustDefenderManagerProvider.get(), (String) this.destinationCodeProvider.get(), (MobileOrderVnEventRecorder) this.vnParsingEventRecorderProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (ReviewAndPurchaseRecyclerModelBuilder) this.recyclerModelBuilderProvider.get(), (SipAndSavorConfigRepository) this.sipAndSavorConfigRepositoryProvider.get(), (MobileOrderOrderSummaryEventRecorder) this.eventRecorderProvider.get(), (InventoryCheckUseCase) this.inventoryCheckProvider.get(), (DinePlanApplicabilityAsyncInvoker) this.dinePlanApplicabilityAsyncInvokerProvider.get(), (WasabiFoodPodAnalyticsUseCase) this.wasabiFoodPodAnalyticsUseCaseProvider.get());
    }
}
