package xv;

import android.content.Context;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<b30.q> localizationUtilsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationManagerMonitorProvider;
    private final c module;
    private final dl0.j<qt.i0> parkHoursManagerProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private u(c cVar, dl0.j<qt.i0> jVar, dl0.j<Context> jVar2, dl0.j<com.disney.wdpro.commons.x> jVar3, dl0.j<js.m> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar6, dl0.j<b30.q> jVar7, dl0.j<com.disney.wdpro.park.analytics.f> jVar8) {
        this.module = cVar;
        this.parkHoursManagerProvider = jVar;
        this.contextProvider = jVar2;
        this.timeProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.locationManagerMonitorProvider = jVar5;
        this.facilityConfigProvider = jVar6;
        this.localizationUtilsProvider = jVar7;
        this.analyticsUtilProvider = jVar8;
    }

    public static u a(c cVar, dl0.j<qt.i0> jVar, dl0.j<Context> jVar2, dl0.j<com.disney.wdpro.commons.x> jVar3, dl0.j<js.m> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar6, dl0.j<b30.q> jVar7, dl0.j<com.disney.wdpro.park.analytics.f> jVar8) {
        return new u(cVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CardSource c(c cVar, qt.i0 i0Var, Context context, com.disney.wdpro.commons.x xVar, js.m mVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, b30.q qVar, com.disney.wdpro.park.analytics.f fVar) {
        return (CardSource) dl0.i.e(cVar.r(i0Var, context, xVar, mVar, lVar, y0Var, qVar, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (qt.i0) this.parkHoursManagerProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationManagerMonitorProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (b30.q) this.localizationUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
