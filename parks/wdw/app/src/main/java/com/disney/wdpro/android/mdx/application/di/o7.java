package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;

/* JADX INFO: loaded from: classes32.dex */
public final class o7 implements jm0.e<com.disney.wdpro.park.dashboard.sources.q0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DiningReservationManager> diningReservationManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.park.util.o> localizationUtilsProvider;
    private final i7 module;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private o7(i7 i7Var, jm0.j<com.disney.wdpro.commons.x> jVar, jm0.j<Context> jVar2, jm0.j<oo.m> jVar3, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar4, jm0.j<DiningReservationManager> jVar5, jm0.j<com.disney.wdpro.commons.utils.l> jVar6, jm0.j<com.disney.wdpro.park.util.o> jVar7) {
        this.module = i7Var;
        this.timeProvider = jVar;
        this.contextProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facetCategoryConfigProvider = jVar4;
        this.diningReservationManagerProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
        this.localizationUtilsProvider = jVar7;
    }

    public static o7 a(i7 i7Var, jm0.j<com.disney.wdpro.commons.x> jVar, jm0.j<Context> jVar2, jm0.j<oo.m> jVar3, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar4, jm0.j<DiningReservationManager> jVar5, jm0.j<com.disney.wdpro.commons.utils.l> jVar6, jm0.j<com.disney.wdpro.park.util.o> jVar7) {
        return new o7(i7Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static com.disney.wdpro.park.dashboard.sources.q0 c(i7 i7Var, com.disney.wdpro.commons.x xVar, Context context, oo.m mVar, com.disney.wdpro.facilityui.manager.k kVar, DiningReservationManager diningReservationManager, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.park.util.o oVar) {
        return (com.disney.wdpro.park.dashboard.sources.q0) jm0.i.e(i7Var.f(xVar, context, mVar, kVar, diningReservationManager, lVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.sources.q0 get() {
        return c(this.module, (com.disney.wdpro.commons.x) this.timeProvider.get(), (Context) this.contextProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get(), (DiningReservationManager) this.diningReservationManagerProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (com.disney.wdpro.park.util.o) this.localizationUtilsProvider.get());
    }
}
