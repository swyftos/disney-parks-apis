package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final tk0.j<u> facilityLocationRuleProvider;
    private final tk0.j<v> facilityStatusRuleProvider;
    private final tk0.j<l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private g(tk0.j<v> jVar, tk0.j<u> jVar2, tk0.j<Context> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar4, tk0.j<l> jVar5, tk0.j<LiveConfigurations> jVar6, tk0.j<y0> jVar7) {
        this.facilityStatusRuleProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.contextProvider = jVar3;
        this.facilityDetailNavigationProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
        this.facilityConfigProvider = jVar7;
    }

    public static g a(tk0.j<v> jVar, tk0.j<u> jVar2, tk0.j<Context> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar4, tk0.j<l> jVar5, tk0.j<LiveConfigurations> jVar6, tk0.j<y0> jVar7) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static f c(v vVar, u uVar, Context context, com.disney.wdpro.facilityui.fragments.finder.d dVar, l lVar, LiveConfigurations liveConfigurations, y0 y0Var) {
        return new f(vVar, uVar, context, dVar, lVar, liveConfigurations, y0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((v) this.facilityStatusRuleProvider.get(), (u) this.facilityLocationRuleProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailNavigationProvider.get(), (l) this.glueTextUtilProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (y0) this.facilityConfigProvider.get());
    }
}
