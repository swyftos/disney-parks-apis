package com.disney.wdpro.opp.dine.launcher.handler;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderMenuHandlerImpl_Factory implements e<MobileOrderMenuHandlerImpl> {
    private final j<ArrivalWindowManager> arrivalWindowManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<MenuEventRecorderWrapper> menuEventRecorderWrapperProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<MobileOrderManager> mobileOrderManagerProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<VnManager> vnManagerProvider;

    private MobileOrderMenuHandlerImpl_Factory(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2, j<ArrivalWindowManager> jVar3, j<MenuEventRecorderWrapper> jVar4, j<MobileOrderCopyProvider> jVar5, j<OppCrashHelper> jVar6, j<OppTimeFormatter> jVar7, j<MobileOrderManager> jVar8, j<VnManager> jVar9, j<OppDataStorageManager> jVar10, j<StickyEventBus> jVar11, j<AuthenticationManager> jVar12, j<OppConfiguration> jVar13) {
        this.oppSessionProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
        this.arrivalWindowManagerProvider = jVar3;
        this.menuEventRecorderWrapperProvider = jVar4;
        this.mobileOrderCopyProvider = jVar5;
        this.oppCrashHelperProvider = jVar6;
        this.oppTimeFormatterProvider = jVar7;
        this.mobileOrderManagerProvider = jVar8;
        this.vnManagerProvider = jVar9;
        this.oppDataStorageManagerProvider = jVar10;
        this.busProvider = jVar11;
        this.authenticationManagerProvider = jVar12;
        this.oppConfigurationProvider = jVar13;
    }

    public static MobileOrderMenuHandlerImpl_Factory create(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2, j<ArrivalWindowManager> jVar3, j<MenuEventRecorderWrapper> jVar4, j<MobileOrderCopyProvider> jVar5, j<OppCrashHelper> jVar6, j<OppTimeFormatter> jVar7, j<MobileOrderManager> jVar8, j<VnManager> jVar9, j<OppDataStorageManager> jVar10, j<StickyEventBus> jVar11, j<AuthenticationManager> jVar12, j<OppConfiguration> jVar13) {
        return new MobileOrderMenuHandlerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static MobileOrderMenuHandlerImpl newInstance(OppSession oppSession, OppAnalyticsHelper oppAnalyticsHelper, ArrivalWindowManager arrivalWindowManager, MenuEventRecorderWrapper menuEventRecorderWrapper, MobileOrderCopyProvider mobileOrderCopyProvider, OppCrashHelper oppCrashHelper, OppTimeFormatter oppTimeFormatter, MobileOrderManager mobileOrderManager, VnManager vnManager, OppDataStorageManager oppDataStorageManager, StickyEventBus stickyEventBus, AuthenticationManager authenticationManager, OppConfiguration oppConfiguration) {
        return new MobileOrderMenuHandlerImpl(oppSession, oppAnalyticsHelper, arrivalWindowManager, menuEventRecorderWrapper, mobileOrderCopyProvider, oppCrashHelper, oppTimeFormatter, mobileOrderManager, vnManager, oppDataStorageManager, stickyEventBus, authenticationManager, oppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuHandlerImpl m1285get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (ArrivalWindowManager) this.arrivalWindowManagerProvider.get(), (MenuEventRecorderWrapper) this.menuEventRecorderWrapperProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (MobileOrderManager) this.mobileOrderManagerProvider.get(), (VnManager) this.vnManagerProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get(), (StickyEventBus) this.busProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
