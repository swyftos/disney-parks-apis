package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class v0 implements tk0.e<t0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final tk0.j<qo.a> tileProvider;

    private v0(tk0.j<com.disney.wdpro.facilityui.maps.r> jVar, tk0.j<qo.a> jVar2, tk0.j<com.disney.wdpro.facilityui.business.v> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<Context> jVar5, tk0.j<LiveConfigurations> jVar6) {
        this.mapConfigurationProvider = jVar;
        this.tileProvider = jVar2;
        this.facilityStatusRuleProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.contextProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
    }

    public static v0 a(tk0.j<com.disney.wdpro.facilityui.maps.r> jVar, tk0.j<qo.a> jVar2, tk0.j<com.disney.wdpro.facilityui.business.v> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<Context> jVar5, tk0.j<LiveConfigurations> jVar6) {
        return new v0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static t0 c(com.disney.wdpro.facilityui.maps.r rVar, qo.a aVar, com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.analytics.k kVar, Context context, LiveConfigurations liveConfigurations) {
        return new t0(rVar, aVar, vVar, kVar, context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c((com.disney.wdpro.facilityui.maps.r) this.mapConfigurationProvider.get(), (qo.a) this.tileProvider.get(), (com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
