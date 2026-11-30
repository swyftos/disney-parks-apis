package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d2 implements tk0.e<c2> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.facilityui.datasources.a0> dataSourceProvider;
    private final tk0.j<eo.a> filterSharedPreferencesWrapperProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;

    private d2(tk0.j<com.disney.wdpro.facilityui.datasources.a0> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<com.disney.wdpro.commons.monitor.v> jVar4, tk0.j<eo.a> jVar5, tk0.j<LiveConfigurations> jVar6) {
        this.dataSourceProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.filterSharedPreferencesWrapperProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
    }

    public static d2 a(tk0.j<com.disney.wdpro.facilityui.datasources.a0> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<com.disney.wdpro.commons.monitor.v> jVar4, tk0.j<eo.a> jVar5, tk0.j<LiveConfigurations> jVar6) {
        return new d2(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static c2 c(com.disney.wdpro.facilityui.datasources.a0 a0Var, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.monitor.v vVar, eo.a aVar, LiveConfigurations liveConfigurations) {
        return new c2(a0Var, kVar, oVar, vVar, aVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c2 get() {
        return c((com.disney.wdpro.facilityui.datasources.a0) this.dataSourceProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get(), (eo.a) this.filterSharedPreferencesWrapperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
