package com.disney.wdpro.opp.dine.activity;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineActivityPresenterImpl_Factory implements e<OppDineActivityPresenterImpl> {
    private final j<ArrivalWindowManager> arrivalWindowManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderMenuEventRecorder> menuEventRecorderProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<OrdersDataProcessingManager> ordersDataProcessingManagerProvider;
    private final j<ResourceWrapper> resourceWrapperProvider;
    private final j<MobileOrderVnEventRecorder> vnEventRecorderProvider;
    private final j<VnManager> vnManagerProvider;

    private OppDineActivityPresenterImpl_Factory(j<StickyEventBus> jVar, j<VnManager> jVar2, j<OrdersDataProcessingManager> jVar3, j<AuthenticationManager> jVar4, j<OppConfiguration> jVar5, j<OppSession> jVar6, j<OppTimeFormatter> jVar7, j<ArrivalWindowManager> jVar8, j<OppAnalyticsHelper> jVar9, j<ResourceWrapper> jVar10, j<OppCrashHelper> jVar11, j<MobileOrderMenuEventRecorder> jVar12, j<MobileOrderVnEventRecorder> jVar13, j<MobileOrderCopyProvider> jVar14, j<OppDataStorageManager> jVar15) {
        this.eventBusProvider = jVar;
        this.vnManagerProvider = jVar2;
        this.ordersDataProcessingManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.oppConfigurationProvider = jVar5;
        this.oppSessionProvider = jVar6;
        this.oppTimeFormatterProvider = jVar7;
        this.arrivalWindowManagerProvider = jVar8;
        this.oppAnalyticsHelperProvider = jVar9;
        this.resourceWrapperProvider = jVar10;
        this.oppCrashHelperProvider = jVar11;
        this.menuEventRecorderProvider = jVar12;
        this.vnEventRecorderProvider = jVar13;
        this.mobileOrderCopyProvider = jVar14;
        this.oppDataStorageManagerProvider = jVar15;
    }

    public static OppDineActivityPresenterImpl_Factory create(j<StickyEventBus> jVar, j<VnManager> jVar2, j<OrdersDataProcessingManager> jVar3, j<AuthenticationManager> jVar4, j<OppConfiguration> jVar5, j<OppSession> jVar6, j<OppTimeFormatter> jVar7, j<ArrivalWindowManager> jVar8, j<OppAnalyticsHelper> jVar9, j<ResourceWrapper> jVar10, j<OppCrashHelper> jVar11, j<MobileOrderMenuEventRecorder> jVar12, j<MobileOrderVnEventRecorder> jVar13, j<MobileOrderCopyProvider> jVar14, j<OppDataStorageManager> jVar15) {
        return new OppDineActivityPresenterImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static OppDineActivityPresenterImpl newInstance(StickyEventBus stickyEventBus, VnManager vnManager, OrdersDataProcessingManager ordersDataProcessingManager, AuthenticationManager authenticationManager, OppConfiguration oppConfiguration, OppSession oppSession, OppTimeFormatter oppTimeFormatter, ArrivalWindowManager arrivalWindowManager, OppAnalyticsHelper oppAnalyticsHelper, ResourceWrapper resourceWrapper, OppCrashHelper oppCrashHelper, MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, MobileOrderVnEventRecorder mobileOrderVnEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, OppDataStorageManager oppDataStorageManager) {
        return new OppDineActivityPresenterImpl(stickyEventBus, vnManager, ordersDataProcessingManager, authenticationManager, oppConfiguration, oppSession, oppTimeFormatter, arrivalWindowManager, oppAnalyticsHelper, resourceWrapper, oppCrashHelper, mobileOrderMenuEventRecorder, mobileOrderVnEventRecorder, mobileOrderCopyProvider, oppDataStorageManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppDineActivityPresenterImpl m970get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (VnManager) this.vnManagerProvider.get(), (OrdersDataProcessingManager) this.ordersDataProcessingManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (OppSession) this.oppSessionProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (ArrivalWindowManager) this.arrivalWindowManagerProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (ResourceWrapper) this.resourceWrapperProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (MobileOrderMenuEventRecorder) this.menuEventRecorderProvider.get(), (MobileOrderVnEventRecorder) this.vnEventRecorderProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get());
    }
}
