package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta.provider.MagicBandsCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.CallResortCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.DigitalKeyCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.DiningPlanCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.FindResortOnMapProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.FolioChargesCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.GetDirectionsToResortCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.NextBusCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider;
import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class i1 implements jm0.e<ResortCTAProvider> {
    private final jm0.j<CallResortCTAProvider> callResortCTAProvider;
    private final jm0.j<CancelReservationCTAProvider> cancelReservationCTAProvider;
    private final jm0.j<DigitalKeyCTAProvider> digitalKeyCTAProvider;
    private final jm0.j<DiningPlanCTAProvider> diningPlanCTAProvider;
    private final jm0.j<FindResortOnMapProvider> findResortOnMapProvider;
    private final jm0.j<FolioChargesCTAProvider> folioChargesCTAProvider;
    private final jm0.j<GetDirectionsToResortCTAProvider> getDirectionsToResortCTAProvider;
    private final jm0.j<MagicBandsCTAProvider> magicBandsCTAProvider;
    private final m0 module;
    private final jm0.j<NextBusCTAProvider> nextBusCTAProvider;

    private i1(m0 m0Var, jm0.j<DigitalKeyCTAProvider> jVar, jm0.j<MagicBandsCTAProvider> jVar2, jm0.j<DiningPlanCTAProvider> jVar3, jm0.j<FolioChargesCTAProvider> jVar4, jm0.j<GetDirectionsToResortCTAProvider> jVar5, jm0.j<CallResortCTAProvider> jVar6, jm0.j<FindResortOnMapProvider> jVar7, jm0.j<NextBusCTAProvider> jVar8, jm0.j<CancelReservationCTAProvider> jVar9) {
        this.module = m0Var;
        this.digitalKeyCTAProvider = jVar;
        this.magicBandsCTAProvider = jVar2;
        this.diningPlanCTAProvider = jVar3;
        this.folioChargesCTAProvider = jVar4;
        this.getDirectionsToResortCTAProvider = jVar5;
        this.callResortCTAProvider = jVar6;
        this.findResortOnMapProvider = jVar7;
        this.nextBusCTAProvider = jVar8;
        this.cancelReservationCTAProvider = jVar9;
    }

    public static i1 a(m0 m0Var, jm0.j<DigitalKeyCTAProvider> jVar, jm0.j<MagicBandsCTAProvider> jVar2, jm0.j<DiningPlanCTAProvider> jVar3, jm0.j<FolioChargesCTAProvider> jVar4, jm0.j<GetDirectionsToResortCTAProvider> jVar5, jm0.j<CallResortCTAProvider> jVar6, jm0.j<FindResortOnMapProvider> jVar7, jm0.j<NextBusCTAProvider> jVar8, jm0.j<CancelReservationCTAProvider> jVar9) {
        return new i1(m0Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static ResortCTAProvider c(m0 m0Var, DigitalKeyCTAProvider digitalKeyCTAProvider, MagicBandsCTAProvider magicBandsCTAProvider, DiningPlanCTAProvider diningPlanCTAProvider, FolioChargesCTAProvider folioChargesCTAProvider, GetDirectionsToResortCTAProvider getDirectionsToResortCTAProvider, CallResortCTAProvider callResortCTAProvider, FindResortOnMapProvider findResortOnMapProvider, NextBusCTAProvider nextBusCTAProvider, CancelReservationCTAProvider cancelReservationCTAProvider) {
        return (ResortCTAProvider) jm0.i.e(m0Var.z(digitalKeyCTAProvider, magicBandsCTAProvider, diningPlanCTAProvider, folioChargesCTAProvider, getDirectionsToResortCTAProvider, callResortCTAProvider, findResortOnMapProvider, nextBusCTAProvider, cancelReservationCTAProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortCTAProvider get() {
        return c(this.module, (DigitalKeyCTAProvider) this.digitalKeyCTAProvider.get(), (MagicBandsCTAProvider) this.magicBandsCTAProvider.get(), (DiningPlanCTAProvider) this.diningPlanCTAProvider.get(), (FolioChargesCTAProvider) this.folioChargesCTAProvider.get(), (GetDirectionsToResortCTAProvider) this.getDirectionsToResortCTAProvider.get(), (CallResortCTAProvider) this.callResortCTAProvider.get(), (FindResortOnMapProvider) this.findResortOnMapProvider.get(), (NextBusCTAProvider) this.nextBusCTAProvider.get(), (CancelReservationCTAProvider) this.cancelReservationCTAProvider.get());
    }
}
