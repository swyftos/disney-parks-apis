package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class v0 implements tk0.e<u0> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DiningReservationManager> diningReservationManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;

    private v0(tk0.j<Context> jVar, tk0.j<DiningReservationManager> jVar2, tk0.j<com.disney.wdpro.park.analytics.f> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar4) {
        this.contextProvider = jVar;
        this.diningReservationManagerProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
        this.parkLibLocalizationUtilsProvider = jVar4;
    }

    public static v0 a(tk0.j<Context> jVar, tk0.j<DiningReservationManager> jVar2, tk0.j<com.disney.wdpro.park.analytics.f> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar4) {
        return new v0(jVar, jVar2, jVar3, jVar4);
    }

    public static u0 c(Context context, DiningReservationManager diningReservationManager, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.dash.couchbase.o oVar) {
        return new u0(context, diningReservationManager, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u0 get() {
        return c((Context) this.contextProvider.get(), (DiningReservationManager) this.diningReservationManagerProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.dash.couchbase.o) this.parkLibLocalizationUtilsProvider.get());
    }
}
