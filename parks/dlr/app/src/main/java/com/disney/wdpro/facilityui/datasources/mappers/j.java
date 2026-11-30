package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final tk0.j<u> facilityLocationRuleProvider;
    private final tk0.j<v> facilityStatusRuleProvider;
    private final tk0.j<l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private j(tk0.j<Context> jVar, tk0.j<u> jVar2, tk0.j<y0> jVar3, tk0.j<v> jVar4, tk0.j<LiveConfigurations> jVar5, tk0.j<l> jVar6, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar7) {
        this.contextProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.facilityConfigProvider = jVar3;
        this.facilityStatusRuleProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
        this.facilityDetailNavigationProvider = jVar7;
    }

    public static j a(tk0.j<Context> jVar, tk0.j<u> jVar2, tk0.j<y0> jVar3, tk0.j<v> jVar4, tk0.j<LiveConfigurations> jVar5, tk0.j<l> jVar6, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar7) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static i c(Context context, u uVar, y0 y0Var, v vVar, LiveConfigurations liveConfigurations, l lVar, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        return new i(context, uVar, y0Var, vVar, liveConfigurations, lVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (u) this.facilityLocationRuleProvider.get(), (y0) this.facilityConfigProvider.get(), (v) this.facilityStatusRuleProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (l) this.glueTextUtilProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailNavigationProvider.get());
    }
}
