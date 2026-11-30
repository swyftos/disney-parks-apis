package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e1 implements tk0.e<d1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private e1(tk0.j<com.disney.wdpro.facilityui.business.v> jVar, tk0.j<Context> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5) {
        this.facilityStatusRuleProvider = jVar;
        this.contextProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static e1 a(tk0.j<com.disney.wdpro.facilityui.business.v> jVar, tk0.j<Context> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5) {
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
