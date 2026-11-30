package com.disney.wdpro.opp.dine.launcher;

import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppNavigationConfig;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class BuyFlowLauncherPresenterImpl_Factory implements e<BuyFlowLauncherPresenterImpl> {
    private final j<ArrivalWindowManager> arrivalWindowManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> eventBusProvider;
    private final j<BuyFlowLauncherEventRecorders> eventRecordersProvider;
    private final j<p> facilityUIManagerProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<MobileOrderManager> mobileOrderManagerProvider;
    private final j<MobileOrderMenuHandler> mobileOrderMenuHandlerProvider;
    private final j<OppNavigationConfig> navigationConfigProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<OrderPlatformInitializer> orderPlatformInitializerProvider;

    private BuyFlowLauncherPresenterImpl_Factory(j<StickyEventBus> jVar, j<MobileOrderManager> jVar2, j<OrderPlatformInitializer> jVar3, j<AuthenticationManager> jVar4, j<OppTimeFormatter> jVar5, j<OppAnalyticsHelper> jVar6, j<OppCrashHelper> jVar7, j<MobileOrderLiveConfigurations> jVar8, j<OppNavigationConfig> jVar9, j<ArrivalWindowManager> jVar10, j<p> jVar11, j<OppConfiguration> jVar12, j<MobileOrderCopyProvider> jVar13, j<BuyFlowLauncherEventRecorders> jVar14, j<MobileOrderMenuHandler> jVar15) {
        this.eventBusProvider = jVar;
        this.mobileOrderManagerProvider = jVar2;
        this.orderPlatformInitializerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.oppTimeFormatterProvider = jVar5;
        this.oppAnalyticsHelperProvider = jVar6;
        this.oppCrashHelperProvider = jVar7;
        this.mobileOrderLiveConfigurationsProvider = jVar8;
        this.navigationConfigProvider = jVar9;
        this.arrivalWindowManagerProvider = jVar10;
        this.facilityUIManagerProvider = jVar11;
        this.oppConfigurationProvider = jVar12;
        this.mobileOrderCopyProvider = jVar13;
        this.eventRecordersProvider = jVar14;
        this.mobileOrderMenuHandlerProvider = jVar15;
    }

    public static BuyFlowLauncherPresenterImpl_Factory create(j<StickyEventBus> jVar, j<MobileOrderManager> jVar2, j<OrderPlatformInitializer> jVar3, j<AuthenticationManager> jVar4, j<OppTimeFormatter> jVar5, j<OppAnalyticsHelper> jVar6, j<OppCrashHelper> jVar7, j<MobileOrderLiveConfigurations> jVar8, j<OppNavigationConfig> jVar9, j<ArrivalWindowManager> jVar10, j<p> jVar11, j<OppConfiguration> jVar12, j<MobileOrderCopyProvider> jVar13, j<BuyFlowLauncherEventRecorders> jVar14, j<MobileOrderMenuHandler> jVar15) {
        return new BuyFlowLauncherPresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static BuyFlowLauncherPresenterImpl newInstance(StickyEventBus stickyEventBus, MobileOrderManager mobileOrderManager, OrderPlatformInitializer orderPlatformInitializer, AuthenticationManager authenticationManager, OppTimeFormatter oppTimeFormatter, OppAnalyticsHelper oppAnalyticsHelper, OppCrashHelper oppCrashHelper, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppNavigationConfig oppNavigationConfig, ArrivalWindowManager arrivalWindowManager, p pVar, OppConfiguration oppConfiguration, MobileOrderCopyProvider mobileOrderCopyProvider, BuyFlowLauncherEventRecorders buyFlowLauncherEventRecorders, MobileOrderMenuHandler mobileOrderMenuHandler) {
        return new BuyFlowLauncherPresenterImpl(stickyEventBus, mobileOrderManager, orderPlatformInitializer, authenticationManager, oppTimeFormatter, oppAnalyticsHelper, oppCrashHelper, mobileOrderLiveConfigurations, oppNavigationConfig, arrivalWindowManager, pVar, oppConfiguration, mobileOrderCopyProvider, buyFlowLauncherEventRecorders, mobileOrderMenuHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuyFlowLauncherPresenterImpl m1280get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (OrderPlatformInitializer) this.orderPlatformInitializerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppNavigationConfig) this.navigationConfigProvider.get(), (ArrivalWindowManager) this.arrivalWindowManagerProvider.get(), (p) this.facilityUIManagerProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (BuyFlowLauncherEventRecorders) this.eventRecordersProvider.get(), (MobileOrderMenuHandler) this.mobileOrderMenuHandlerProvider.get());
    }
}
