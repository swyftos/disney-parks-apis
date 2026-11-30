package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class n0 implements tk0.e<m0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<po.a> clusterRendererHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final tk0.j<qo.a> tileProvider;

    private n0(tk0.j<com.disney.wdpro.facilityui.maps.r> jVar, tk0.j<qo.a> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<Context> jVar4, tk0.j<LiveConfigurations> jVar5, tk0.j<po.a> jVar6) {
        this.mapConfigurationProvider = jVar;
        this.tileProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.contextProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.clusterRendererHelperProvider = jVar6;
    }

    public static n0 a(tk0.j<com.disney.wdpro.facilityui.maps.r> jVar, tk0.j<qo.a> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<Context> jVar4, tk0.j<LiveConfigurations> jVar5, tk0.j<po.a> jVar6) {
        return new n0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static m0 c(com.disney.wdpro.facilityui.maps.r rVar, qo.a aVar, com.disney.wdpro.analytics.k kVar, Context context, LiveConfigurations liveConfigurations, po.a aVar2) {
        return new m0(rVar, aVar, kVar, context, liveConfigurations, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c((com.disney.wdpro.facilityui.maps.r) this.mapConfigurationProvider.get(), (qo.a) this.tileProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (po.a) this.clusterRendererHelperProvider.get());
    }
}
