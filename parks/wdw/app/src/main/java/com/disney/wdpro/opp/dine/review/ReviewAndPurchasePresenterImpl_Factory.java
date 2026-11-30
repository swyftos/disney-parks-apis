package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: classes15.dex */
public final class ReviewAndPurchasePresenterImpl_Factory implements jm0.e<ReviewAndPurchasePresenterImpl> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<ConfirmationScreenAnalyticsManager> confirmationScreenAnalyticsManagerProvider;
    private final jm0.j<String> destinationCodeProvider;
    private final jm0.j<DinePlanApplicabilityAsyncInvoker> dinePlanApplicabilityAsyncInvokerProvider;
    private final jm0.j<MobileOrderOrderSummaryEventRecorder> eventRecorderProvider;
    private final jm0.j<InventoryCheckUseCase> inventoryCheckProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final jm0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final jm0.j<MobileOrderManager> mobileOrderManagerProvider;
    private final jm0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final jm0.j<OppConfiguration> oppConfigurationProvider;
    private final jm0.j<OppCrashHelper> oppCrashHelperProvider;
    private final jm0.j<OppOrderNotificationBuilder> oppOrderNotificationBuilderProvider;
    private final jm0.j<OppTimeFormatter> oppTimeFormatterProvider;
    private final jm0.j<OppTrustDefenderManager> oppTrustDefenderManagerProvider;
    private final jm0.j<OppProfileManager> profileManagerProvider;
    private final jm0.j<ReviewAndPurchaseRecyclerModelBuilder> recyclerModelBuilderProvider;
    private final jm0.j<SipAndSavorConfigRepository> sipAndSavorConfigRepositoryProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<MobileOrderVnEventRecorder> vnParsingEventRecorderProvider;
    private final jm0.j<WasabiFoodPodAnalyticsUseCase> wasabiFoodPodAnalyticsUseCaseProvider;

    private ReviewAndPurchasePresenterImpl_Factory(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<MobileOrderLiveConfigurations> jVar3, jm0.j<OppProfileManager> jVar4, jm0.j<MobileOrderManager> jVar5, jm0.j<OppAnalyticsHelper> jVar6, jm0.j<ConfirmationScreenAnalyticsManager> jVar7, jm0.j<x> jVar8, jm0.j<com.disney.wdpro.commons.monitor.l> jVar9, jm0.j<OppTimeFormatter> jVar10, jm0.j<OppCrashHelper> jVar11, jm0.j<OppConfiguration> jVar12, jm0.j<OppOrderNotificationBuilder> jVar13, jm0.j<OppTrustDefenderManager> jVar14, jm0.j<String> jVar15, jm0.j<MobileOrderVnEventRecorder> jVar16, jm0.j<MobileOrderCopyProvider> jVar17, jm0.j<ReviewAndPurchaseRecyclerModelBuilder> jVar18, jm0.j<SipAndSavorConfigRepository> jVar19, jm0.j<MobileOrderOrderSummaryEventRecorder> jVar20, jm0.j<InventoryCheckUseCase> jVar21, jm0.j<DinePlanApplicabilityAsyncInvoker> jVar22, jm0.j<WasabiFoodPodAnalyticsUseCase> jVar23) {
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

    public static ReviewAndPurchasePresenterImpl_Factory create(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<MobileOrderLiveConfigurations> jVar3, jm0.j<OppProfileManager> jVar4, jm0.j<MobileOrderManager> jVar5, jm0.j<OppAnalyticsHelper> jVar6, jm0.j<ConfirmationScreenAnalyticsManager> jVar7, jm0.j<x> jVar8, jm0.j<com.disney.wdpro.commons.monitor.l> jVar9, jm0.j<OppTimeFormatter> jVar10, jm0.j<OppCrashHelper> jVar11, jm0.j<OppConfiguration> jVar12, jm0.j<OppOrderNotificationBuilder> jVar13, jm0.j<OppTrustDefenderManager> jVar14, jm0.j<String> jVar15, jm0.j<MobileOrderVnEventRecorder> jVar16, jm0.j<MobileOrderCopyProvider> jVar17, jm0.j<ReviewAndPurchaseRecyclerModelBuilder> jVar18, jm0.j<SipAndSavorConfigRepository> jVar19, jm0.j<MobileOrderOrderSummaryEventRecorder> jVar20, jm0.j<InventoryCheckUseCase> jVar21, jm0.j<DinePlanApplicabilityAsyncInvoker> jVar22, jm0.j<WasabiFoodPodAnalyticsUseCase> jVar23) {
        return new ReviewAndPurchasePresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23);
    }

    public static ReviewAndPurchasePresenterImpl newInstance(StickyEventBus stickyEventBus, AuthenticationManager authenticationManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppProfileManager oppProfileManager, MobileOrderManager mobileOrderManager, OppAnalyticsHelper oppAnalyticsHelper, ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager, x xVar, com.disney.wdpro.commons.monitor.l lVar, OppTimeFormatter oppTimeFormatter, OppCrashHelper oppCrashHelper, OppConfiguration oppConfiguration, OppOrderNotificationBuilder oppOrderNotificationBuilder, OppTrustDefenderManager oppTrustDefenderManager, String str, MobileOrderVnEventRecorder mobileOrderVnEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, ReviewAndPurchaseRecyclerModelBuilder reviewAndPurchaseRecyclerModelBuilder, SipAndSavorConfigRepository sipAndSavorConfigRepository, MobileOrderOrderSummaryEventRecorder mobileOrderOrderSummaryEventRecorder, InventoryCheckUseCase inventoryCheckUseCase, DinePlanApplicabilityAsyncInvoker dinePlanApplicabilityAsyncInvoker, WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase) {
        return new ReviewAndPurchasePresenterImpl(stickyEventBus, authenticationManager, mobileOrderLiveConfigurations, oppProfileManager, mobileOrderManager, oppAnalyticsHelper, confirmationScreenAnalyticsManager, xVar, lVar, oppTimeFormatter, oppCrashHelper, oppConfiguration, oppOrderNotificationBuilder, oppTrustDefenderManager, str, mobileOrderVnEventRecorder, mobileOrderCopyProvider, reviewAndPurchaseRecyclerModelBuilder, sipAndSavorConfigRepository, mobileOrderOrderSummaryEventRecorder, inventoryCheckUseCase, dinePlanApplicabilityAsyncInvoker, wasabiFoodPodAnalyticsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchasePresenterImpl m375get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppProfileManager) this.profileManagerProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (ConfirmationScreenAnalyticsManager) this.confirmationScreenAnalyticsManagerProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (OppOrderNotificationBuilder) this.oppOrderNotificationBuilderProvider.get(), (OppTrustDefenderManager) this.oppTrustDefenderManagerProvider.get(), (String) this.destinationCodeProvider.get(), (MobileOrderVnEventRecorder) this.vnParsingEventRecorderProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (ReviewAndPurchaseRecyclerModelBuilder) this.recyclerModelBuilderProvider.get(), (SipAndSavorConfigRepository) this.sipAndSavorConfigRepositoryProvider.get(), (MobileOrderOrderSummaryEventRecorder) this.eventRecorderProvider.get(), (InventoryCheckUseCase) this.inventoryCheckProvider.get(), (DinePlanApplicabilityAsyncInvoker) this.dinePlanApplicabilityAsyncInvokerProvider.get(), (WasabiFoodPodAnalyticsUseCase) this.wasabiFoodPodAnalyticsUseCaseProvider.get());
    }
}
