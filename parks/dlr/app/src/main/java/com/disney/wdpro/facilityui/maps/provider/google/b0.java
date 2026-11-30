package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b0 implements tk0.e<a0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final tk0.j<qo.a> tileProvider;

    private b0(tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.facilityui.maps.r> jVar2, tk0.j<qo.a> jVar3, tk0.j<com.disney.wdpro.facilityui.business.v> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5, tk0.j<Context> jVar6, tk0.j<LiveConfigurations> jVar7) {
        this.locationMonitorProvider = jVar;
        this.mapConfigurationProvider = jVar2;
        this.tileProvider = jVar3;
        this.facilityStatusRuleProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.contextProvider = jVar6;
        this.liveConfigurationsProvider = jVar7;
    }

    public static b0 a(tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.facilityui.maps.r> jVar2, tk0.j<qo.a> jVar3, tk0.j<com.disney.wdpro.facilityui.business.v> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5, tk0.j<Context> jVar6, tk0.j<LiveConfigurations> jVar7) {
        return new b0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static a0 c(com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.facilityui.maps.r rVar, qo.a aVar, com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.analytics.k kVar, Context context, LiveConfigurations liveConfigurations) {
        return new a0(lVar, rVar, aVar, vVar, kVar, context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.facilityui.maps.r) this.mapConfigurationProvider.get(), (qo.a) this.tileProvider.get(), (com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
