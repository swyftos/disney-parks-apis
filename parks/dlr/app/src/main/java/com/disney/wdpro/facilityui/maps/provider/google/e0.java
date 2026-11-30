package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e0 implements tk0.e<d0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<po.a> clusterRendererHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final tk0.j<qo.a> tileProvider;

    private e0(tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.facilityui.maps.r> jVar2, tk0.j<qo.a> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<Context> jVar5, tk0.j<LiveConfigurations> jVar6, tk0.j<po.a> jVar7) {
        this.locationMonitorProvider = jVar;
        this.mapConfigurationProvider = jVar2;
        this.tileProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.contextProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
        this.clusterRendererHelperProvider = jVar7;
    }

    public static e0 a(tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.facilityui.maps.r> jVar2, tk0.j<qo.a> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<Context> jVar5, tk0.j<LiveConfigurations> jVar6, tk0.j<po.a> jVar7) {
        return new e0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static d0 c(com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.facilityui.maps.r rVar, qo.a aVar, com.disney.wdpro.analytics.k kVar, Context context, LiveConfigurations liveConfigurations, po.a aVar2) {
        return new d0(lVar, rVar, aVar, kVar, context, liveConfigurations, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        return c((com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.facilityui.maps.r) this.mapConfigurationProvider.get(), (qo.a) this.tileProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (po.a) this.clusterRendererHelperProvider.get());
    }
}
