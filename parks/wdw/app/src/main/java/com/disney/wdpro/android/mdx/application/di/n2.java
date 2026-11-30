package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: classes32.dex */
public final class n2 implements jm0.e<CardSource> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.park.util.o> localizationUtilsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationManagerMonitorProvider;
    private final g2 module;
    private final jm0.j<com.disney.wdpro.facilityui.manager.a1> parkHoursManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private n2(g2 g2Var, jm0.j<com.disney.wdpro.facilityui.manager.a1> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.commons.x> jVar3, jm0.j<oo.m> jVar4, jm0.j<com.disney.wdpro.commons.monitor.l> jVar5, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar6, jm0.j<com.disney.wdpro.park.util.o> jVar7, jm0.j<com.disney.wdpro.park.analytics.f> jVar8) {
        this.module = g2Var;
        this.parkHoursManagerProvider = jVar;
        this.contextProvider = jVar2;
        this.timeProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.locationManagerMonitorProvider = jVar5;
        this.facilityConfigProvider = jVar6;
        this.localizationUtilsProvider = jVar7;
        this.analyticsUtilProvider = jVar8;
    }

    public static n2 a(g2 g2Var, jm0.j<com.disney.wdpro.facilityui.manager.a1> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.commons.x> jVar3, jm0.j<oo.m> jVar4, jm0.j<com.disney.wdpro.commons.monitor.l> jVar5, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar6, jm0.j<com.disney.wdpro.park.util.o> jVar7, jm0.j<com.disney.wdpro.park.analytics.f> jVar8) {
        return new n2(g2Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CardSource c(g2 g2Var, com.disney.wdpro.facilityui.manager.a1 a1Var, Context context, com.disney.wdpro.commons.x xVar, oo.m mVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.park.util.o oVar, com.disney.wdpro.park.analytics.f fVar) {
        return (CardSource) jm0.i.e(g2Var.g(a1Var, context, xVar, mVar, lVar, y0Var, oVar, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.a1) this.parkHoursManagerProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationManagerMonitorProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (com.disney.wdpro.park.util.o) this.localizationUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
