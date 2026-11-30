package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.fragments.y0;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements jm0.e<y> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<o> diningFacetStrategyProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private z(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<o> jVar3, jm0.j<y0> jVar4, jm0.j<LiveConfigurations> jVar5, jm0.j<com.disney.wdpro.commons.utils.l> jVar6) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.diningFacetStrategyProvider = jVar3;
        this.facilityConfigProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
    }

    public static z a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<o> jVar3, jm0.j<y0> jVar4, jm0.j<LiveConfigurations> jVar5, jm0.j<com.disney.wdpro.commons.utils.l> jVar6) {
        return new z(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static y c(Context context, com.disney.wdpro.commons.x xVar, o oVar, y0 y0Var, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar) {
        return new y(context, xVar, oVar, y0Var, liveConfigurations, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (o) this.diningFacetStrategyProvider.get(), (y0) this.facilityConfigProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
