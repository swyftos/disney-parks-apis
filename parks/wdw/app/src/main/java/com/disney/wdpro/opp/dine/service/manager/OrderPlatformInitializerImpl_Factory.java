package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class OrderPlatformInitializerImpl_Factory implements e<OrderPlatformInitializerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppProfileManager> oppProfileManagerProvider;
    private final j<VnManager> vnManagerProvider;

    private OrderPlatformInitializerImpl_Factory(j<StickyEventBus> jVar, j<VnManager> jVar2, j<AuthenticationManager> jVar3, j<OppProfileManager> jVar4, j<MobileOrderLiveConfigurations> jVar5, j<OppCrashHelper> jVar6) {
        this.eventBusProvider = jVar;
        this.vnManagerProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.oppProfileManagerProvider = jVar4;
        this.mobileOrderLiveConfigurationsProvider = jVar5;
        this.oppCrashHelperProvider = jVar6;
    }

    public static OrderPlatformInitializerImpl_Factory create(j<StickyEventBus> jVar, j<VnManager> jVar2, j<AuthenticationManager> jVar3, j<OppProfileManager> jVar4, j<MobileOrderLiveConfigurations> jVar5, j<OppCrashHelper> jVar6) {
        return new OrderPlatformInitializerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrderPlatformInitializerImpl newInstance(StickyEventBus stickyEventBus, VnManager vnManager, AuthenticationManager authenticationManager, OppProfileManager oppProfileManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppCrashHelper oppCrashHelper) {
        return new OrderPlatformInitializerImpl(stickyEventBus, vnManager, authenticationManager, oppProfileManager, mobileOrderLiveConfigurations, oppCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderPlatformInitializerImpl m426get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (VnManager) this.vnManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppProfileManager) this.oppProfileManagerProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get());
    }
}
