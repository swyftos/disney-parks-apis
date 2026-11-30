package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d2 implements tk0.e<com.disney.wdpro.park.dashboard.i> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authMgrProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.e> commonLocationUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.k> dashboardSourcesProvider;
    private final tk0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<hm.a> localeMgrProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final n1 module;

    private d2(n1 n1Var, tk0.j<Context> jVar, tk0.j<hm.a> jVar2, tk0.j<com.disney.wdpro.commons.monitor.l> jVar3, tk0.j<com.disney.wdpro.commons.k> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<LiveConfigurations> jVar6, tk0.j<kotlinx.coroutines.l0> jVar7, tk0.j<com.disney.wdpro.commons.utils.e> jVar8, tk0.j<com.disney.wdpro.park.dashboard.k> jVar9) {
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

    public static d2 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<hm.a> jVar2, tk0.j<com.disney.wdpro.commons.monitor.l> jVar3, tk0.j<com.disney.wdpro.commons.k> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<LiveConfigurations> jVar6, tk0.j<kotlinx.coroutines.l0> jVar7, tk0.j<com.disney.wdpro.commons.utils.e> jVar8, tk0.j<com.disney.wdpro.park.dashboard.k> jVar9) {
        return new d2(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static com.disney.wdpro.park.dashboard.i c(n1 n1Var, Context context, hm.a aVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, com.disney.wdpro.httpclient.authentication.f fVar, LiveConfigurations liveConfigurations, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.commons.utils.e eVar, com.disney.wdpro.park.dashboard.k kVar2) {
        return (com.disney.wdpro.park.dashboard.i) tk0.i.e(n1Var.O(context, aVar, lVar, kVar, fVar, liveConfigurations, l0Var, eVar, kVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.i get() {
        return c(this.module, (Context) this.contextProvider.get(), (hm.a) this.localeMgrProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authMgrProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.utils.e) this.commonLocationUtilsProvider.get(), (com.disney.wdpro.park.dashboard.k) this.dashboardSourcesProvider.get());
    }
}
