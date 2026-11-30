package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r0 implements tk0.e<q0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<DiningReservationManager> diningReservationManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private r0(tk0.j<com.disney.wdpro.commons.x> jVar, tk0.j<Context> jVar2, tk0.j<yn.l> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar4, tk0.j<DiningReservationManager> jVar5, tk0.j<DestinationCode> jVar6, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar7, tk0.j<com.disney.wdpro.commons.utils.l> jVar8) {
        this.timeProvider = jVar;
        this.contextProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facetCategoryConfigProvider = jVar4;
        this.diningReservationManagerProvider = jVar5;
        this.destinationCodeProvider = jVar6;
        this.parkLibLocalizationUtilsProvider = jVar7;
        this.glueTextUtilProvider = jVar8;
    }

    public static r0 a(tk0.j<com.disney.wdpro.commons.x> jVar, tk0.j<Context> jVar2, tk0.j<yn.l> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar4, tk0.j<DiningReservationManager> jVar5, tk0.j<DestinationCode> jVar6, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar7, tk0.j<com.disney.wdpro.commons.utils.l> jVar8) {
        return new r0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static q0 c(com.disney.wdpro.commons.x xVar, Context context, yn.l lVar, com.disney.wdpro.facilityui.manager.i iVar, DiningReservationManager diningReservationManager, DestinationCode destinationCode, com.disney.wdpro.dash.couchbase.o oVar, com.disney.wdpro.commons.utils.l lVar2) {
        return new q0(xVar, context, lVar, iVar, diningReservationManager, destinationCode, oVar, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q0 get() {
        return c((com.disney.wdpro.commons.x) this.timeProvider.get(), (Context) this.contextProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.i) this.facetCategoryConfigProvider.get(), (DiningReservationManager) this.diningReservationManagerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (com.disney.wdpro.dash.couchbase.o) this.parkLibLocalizationUtilsProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
