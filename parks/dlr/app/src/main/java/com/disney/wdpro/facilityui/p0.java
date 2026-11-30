package com.disney.wdpro.facilityui;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class p0 implements tk0.e<com.disney.wdpro.facilityui.adapters.a> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final d module;

    private p0(d dVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.facilityui.business.u> jVar2, tk0.j<com.disney.wdpro.facilityui.business.v> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4, tk0.j<LiveConfigurations> jVar5, tk0.j<com.disney.wdpro.commons.utils.l> jVar6) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.facilityStatusRuleProvider = jVar3;
        this.facilityConfigProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
    }

    public static p0 a(d dVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.facilityui.business.u> jVar2, tk0.j<com.disney.wdpro.facilityui.business.v> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4, tk0.j<LiveConfigurations> jVar5, tk0.j<com.disney.wdpro.commons.utils.l> jVar6) {
        return new p0(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static com.disney.wdpro.facilityui.adapters.a c(d dVar, Context context, com.disney.wdpro.facilityui.business.u uVar, com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar) {
        return (com.disney.wdpro.facilityui.adapters.a) tk0.i.e(dVar.M(context, uVar, vVar, y0Var, liveConfigurations, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.adapters.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.business.u) this.facilityLocationRuleProvider.get(), (com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
