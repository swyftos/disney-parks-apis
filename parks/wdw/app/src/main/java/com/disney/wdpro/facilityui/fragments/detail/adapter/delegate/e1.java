package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements jm0.e<d1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;

    private e1(jm0.j<com.disney.wdpro.facilityui.business.v> jVar, jm0.j<Context> jVar2, jm0.j<LiveConfigurations> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5) {
        this.facilityStatusRuleProvider = jVar;
        this.contextProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static e1 a(jm0.j<com.disney.wdpro.facilityui.business.v> jVar, jm0.j<Context> jVar2, jm0.j<LiveConfigurations> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5) {
        return new e1(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d1 c(com.disney.wdpro.facilityui.business.v vVar, Context context, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.k kVar) {
        return new d1(vVar, context, liveConfigurations, lVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d1 get() {
        return c((com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
