package com.disney.wdpro.opp.dine.order.details;

import com.disney.wdpro.opp.dine.analytics.OrderDetailScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunner;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.util.NotificationManagerWrapper;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OrderDetailPresenterImpl_Factory implements tk0.e<OrderDetailPresenterImpl> {
    private final tk0.j<CancelBeingPreparedFoodPodOrderRunner> cancelBeingPreparedFoodPodOrderRunnerProvider;
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<StickyEventBus> eventBusProvider;
    private final tk0.j<MobileOrderOrderDetailEventRecorder> eventRecorderProvider;
    private final tk0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final tk0.j<MobileOrderManager> mobileOrderManagerProvider;
    private final tk0.j<NotificationManagerWrapper> notificationManagerWrapperProvider;
    private final tk0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final tk0.j<OppConfiguration> oppConfigurationProvider;
    private final tk0.j<OppCrashHelper> oppCrashHelperProvider;
    private final tk0.j<OppProfileManager> oppProfileManagerProvider;
    private final tk0.j<OppTimeFormatter> oppTimeFormatterProvider;
    private final tk0.j<OrderDetailScreenAnalyticsManager> orderDetailScreenAnalyticsManagerProvider;
    private final tk0.j<OrderPlatformInitializer> orderPlatformInitializerProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<MobileOrderVnEventRecorder> vnEventRecorderProvider;
    private final tk0.j<VnManager> vnManagerProvider;
    private final tk0.j<WasabiFoodPodAnalyticsUseCase> wasabiFoodPodAnalyticsUseCaseProvider;
    private final tk0.j<WasabiFoodPodRecordEventUseCase> wasabiFoodPodRecordEventUseCaseProvider;

    private OrderDetailPresenterImpl_Factory(tk0.j<StickyEventBus> jVar, tk0.j<VnManager> jVar2, tk0.j<OppConfiguration> jVar3, tk0.j<MobileOrderLiveConfigurations> jVar4, tk0.j<OppProfileManager> jVar5, tk0.j<OppAnalyticsHelper> jVar6, tk0.j<OrderPlatformInitializer> jVar7, tk0.j<NotificationManagerWrapper> jVar8, tk0.j<OppCrashHelper> jVar9, tk0.j<OppTimeFormatter> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<MobileOrderVnEventRecorder> jVar12, tk0.j<OrderDetailScreenAnalyticsManager> jVar13, tk0.j<MobileOrderOrderDetailEventRecorder> jVar14, tk0.j<MobileOrderCopyProvider> jVar15, tk0.j<MobileOrderManager> jVar16, tk0.j<WasabiFoodPodRecordEventUseCase> jVar17, tk0.j<WasabiFoodPodAnalyticsUseCase> jVar18, tk0.j<CancelBeingPreparedFoodPodOrderRunner> jVar19) {
        this.eventBusProvider = jVar;
        this.vnManagerProvider = jVar2;
        this.oppConfigurationProvider = jVar3;
        this.mobileOrderLiveConfigurationsProvider = jVar4;
        this.oppProfileManagerProvider = jVar5;
        this.oppAnalyticsHelperProvider = jVar6;
        this.orderPlatformInitializerProvider = jVar7;
        this.notificationManagerWrapperProvider = jVar8;
        this.oppCrashHelperProvider = jVar9;
        this.oppTimeFormatterProvider = jVar10;
        this.timeProvider = jVar11;
        this.vnEventRecorderProvider = jVar12;
        this.orderDetailScreenAnalyticsManagerProvider = jVar13;
        this.eventRecorderProvider = jVar14;
        this.copyProvider = jVar15;
        this.mobileOrderManagerProvider = jVar16;
        this.wasabiFoodPodRecordEventUseCaseProvider = jVar17;
        this.wasabiFoodPodAnalyticsUseCaseProvider = jVar18;
        this.cancelBeingPreparedFoodPodOrderRunnerProvider = jVar19;
    }

    public static OrderDetailPresenterImpl_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<VnManager> jVar2, tk0.j<OppConfiguration> jVar3, tk0.j<MobileOrderLiveConfigurations> jVar4, tk0.j<OppProfileManager> jVar5, tk0.j<OppAnalyticsHelper> jVar6, tk0.j<OrderPlatformInitializer> jVar7, tk0.j<NotificationManagerWrapper> jVar8, tk0.j<OppCrashHelper> jVar9, tk0.j<OppTimeFormatter> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<MobileOrderVnEventRecorder> jVar12, tk0.j<OrderDetailScreenAnalyticsManager> jVar13, tk0.j<MobileOrderOrderDetailEventRecorder> jVar14, tk0.j<MobileOrderCopyProvider> jVar15, tk0.j<MobileOrderManager> jVar16, tk0.j<WasabiFoodPodRecordEventUseCase> jVar17, tk0.j<WasabiFoodPodAnalyticsUseCase> jVar18, tk0.j<CancelBeingPreparedFoodPodOrderRunner> jVar19) {
        return new OrderDetailPresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static OrderDetailPresenterImpl newInstance(StickyEventBus stickyEventBus, VnManager vnManager, OppConfiguration oppConfiguration, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppProfileManager oppProfileManager, OppAnalyticsHelper oppAnalyticsHelper, OrderPlatformInitializer orderPlatformInitializer, NotificationManagerWrapper notificationManagerWrapper, OppCrashHelper oppCrashHelper, OppTimeFormatter oppTimeFormatter, com.disney.wdpro.commons.x xVar, MobileOrderVnEventRecorder mobileOrderVnEventRecorder, OrderDetailScreenAnalyticsManager orderDetailScreenAnalyticsManager, MobileOrderOrderDetailEventRecorder mobileOrderOrderDetailEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderManager mobileOrderManager, WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase, WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase, CancelBeingPreparedFoodPodOrderRunner cancelBeingPreparedFoodPodOrderRunner) {
        return new OrderDetailPresenterImpl(stickyEventBus, vnManager, oppConfiguration, mobileOrderLiveConfigurations, oppProfileManager, oppAnalyticsHelper, orderPlatformInitializer, notificationManagerWrapper, oppCrashHelper, oppTimeFormatter, xVar, mobileOrderVnEventRecorder, orderDetailScreenAnalyticsManager, mobileOrderOrderDetailEventRecorder, mobileOrderCopyProvider, mobileOrderManager, wasabiFoodPodRecordEventUseCase, wasabiFoodPodAnalyticsUseCase, cancelBeingPreparedFoodPodOrderRunner);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderDetailPresenterImpl m361get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (VnManager) this.vnManagerProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppProfileManager) this.oppProfileManagerProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OrderPlatformInitializer) this.orderPlatformInitializerProvider.get(), (NotificationManagerWrapper) this.notificationManagerWrapperProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (MobileOrderVnEventRecorder) this.vnEventRecorderProvider.get(), (OrderDetailScreenAnalyticsManager) this.orderDetailScreenAnalyticsManagerProvider.get(), (MobileOrderOrderDetailEventRecorder) this.eventRecorderProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (WasabiFoodPodRecordEventUseCase) this.wasabiFoodPodRecordEventUseCaseProvider.get(), (WasabiFoodPodAnalyticsUseCase) this.wasabiFoodPodAnalyticsUseCaseProvider.get(), (CancelBeingPreparedFoodPodOrderRunner) this.cancelBeingPreparedFoodPodOrderRunnerProvider.get());
    }
}
