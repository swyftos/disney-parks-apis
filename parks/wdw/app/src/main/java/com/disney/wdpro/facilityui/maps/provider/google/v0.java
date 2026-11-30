package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements jm0.e<t0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final jm0.j<fp.a> tileProvider;

    private v0(jm0.j<com.disney.wdpro.facilityui.maps.r> jVar, jm0.j<fp.a> jVar2, jm0.j<com.disney.wdpro.facilityui.business.v> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<Context> jVar5, jm0.j<LiveConfigurations> jVar6) {
        this.mapConfigurationProvider = jVar;
        this.tileProvider = jVar2;
        this.facilityStatusRuleProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.contextProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
    }

    public static v0 a(jm0.j<com.disney.wdpro.facilityui.maps.r> jVar, jm0.j<fp.a> jVar2, jm0.j<com.disney.wdpro.facilityui.business.v> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<Context> jVar5, jm0.j<LiveConfigurations> jVar6) {
        return new v0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static t0 c(com.disney.wdpro.facilityui.maps.r rVar, fp.a aVar, com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.analytics.k kVar, Context context, LiveConfigurations liveConfigurations) {
        return new t0(rVar, aVar, vVar, kVar, context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c((com.disney.wdpro.facilityui.maps.r) this.mapConfigurationProvider.get(), (fp.a) this.tileProvider.get(), (com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
