package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p5 implements tk0.e<CardSource> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationManagerMonitorProvider;
    private final j5 module;
    private final tk0.j<com.disney.wdpro.facilityui.manager.j0> parkHoursManagerProvider;
    private final tk0.j<com.disney.wdpro.park.util.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private p5(j5 j5Var, tk0.j<com.disney.wdpro.facilityui.manager.j0> jVar, tk0.j<Context> jVar2, tk0.j<com.disney.wdpro.commons.x> jVar3, tk0.j<yn.l> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar6, tk0.j<com.disney.wdpro.park.analytics.f> jVar7, tk0.j<com.disney.wdpro.park.util.o> jVar8) {
        this.module = j5Var;
        this.parkHoursManagerProvider = jVar;
        this.contextProvider = jVar2;
        this.timeProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.locationManagerMonitorProvider = jVar5;
        this.facilityConfigProvider = jVar6;
        this.analyticsUtilProvider = jVar7;
        this.parkLibLocalizationUtilsProvider = jVar8;
    }

    public static p5 a(j5 j5Var, tk0.j<com.disney.wdpro.facilityui.manager.j0> jVar, tk0.j<Context> jVar2, tk0.j<com.disney.wdpro.commons.x> jVar3, tk0.j<yn.l> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar6, tk0.j<com.disney.wdpro.park.analytics.f> jVar7, tk0.j<com.disney.wdpro.park.util.o> jVar8) {
        return new p5(j5Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CardSource c(j5 j5Var, com.disney.wdpro.facilityui.manager.j0 j0Var, Context context, com.disney.wdpro.commons.x xVar, yn.l lVar, com.disney.wdpro.commons.monitor.l lVar2, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.util.o oVar) {
        return (CardSource) tk0.i.e(j5Var.f(j0Var, context, xVar, lVar, lVar2, y0Var, fVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.j0) this.parkHoursManagerProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationManagerMonitorProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.park.util.o) this.parkLibLocalizationUtilsProvider.get());
    }
}
