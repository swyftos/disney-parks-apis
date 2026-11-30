package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class d2 implements jm0.e<com.disney.wdpro.park.dashboard.i> {
    private final jm0.j<AuthenticationManager> authMgrProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.e> commonLocationUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.k> dashboardSourcesProvider;
    private final jm0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<an.a> localeMgrProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final n1 module;

    private d2(n1 n1Var, jm0.j<Context> jVar, jm0.j<an.a> jVar2, jm0.j<com.disney.wdpro.commons.monitor.l> jVar3, jm0.j<com.disney.wdpro.commons.k> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<LiveConfigurations> jVar6, jm0.j<kotlinx.coroutines.l0> jVar7, jm0.j<com.disney.wdpro.commons.utils.e> jVar8, jm0.j<com.disney.wdpro.park.dashboard.k> jVar9) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.localeMgrProvider = jVar2;
        this.locationMonitorProvider = jVar3;
        this.mapConfigurationProvider = jVar4;
        this.authMgrProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
        this.ioDispatcherProvider = jVar7;
        this.commonLocationUtilsProvider = jVar8;
        this.dashboardSourcesProvider = jVar9;
    }

    public static d2 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<an.a> jVar2, jm0.j<com.disney.wdpro.commons.monitor.l> jVar3, jm0.j<com.disney.wdpro.commons.k> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<LiveConfigurations> jVar6, jm0.j<kotlinx.coroutines.l0> jVar7, jm0.j<com.disney.wdpro.commons.utils.e> jVar8, jm0.j<com.disney.wdpro.park.dashboard.k> jVar9) {
        return new d2(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static com.disney.wdpro.park.dashboard.i c(n1 n1Var, Context context, an.a aVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, AuthenticationManager authenticationManager, LiveConfigurations liveConfigurations, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.commons.utils.e eVar, com.disney.wdpro.park.dashboard.k kVar2) {
        return (com.disney.wdpro.park.dashboard.i) jm0.i.e(n1Var.O(context, aVar, lVar, kVar, authenticationManager, liveConfigurations, l0Var, eVar, kVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.i get() {
        return c(this.module, (Context) this.contextProvider.get(), (an.a) this.localeMgrProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (AuthenticationManager) this.authMgrProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.utils.e) this.commonLocationUtilsProvider.get(), (com.disney.wdpro.park.dashboard.k) this.dashboardSourcesProvider.get());
    }
}
