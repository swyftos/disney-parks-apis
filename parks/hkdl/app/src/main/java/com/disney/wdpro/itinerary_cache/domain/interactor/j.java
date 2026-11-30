package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class j extends n0<FDSItem> {
    private final mw.f fdsItemDao;

    @Inject
    j(mw.n nVar, mw.l1 l1Var, mw.f fVar) {
        super(nVar, l1Var);
        this.fdsItemDao = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, FDSItem fDSItem, sw.g gVar) {
        super.c(str, fDSItem, gVar);
        sw.h hVar = new sw.h(new uw.f(this.encryptionHelper, fDSItem.getId()));
        hVar.z(fDSItem.isAllDay());
        hVar.H(new uw.d(this.encryptionHelper, fDSItem.getGuestsWithRedemptionsRemaining()));
        hVar.K(fDSItem.hasMultipleExperiences());
        hVar.L(fDSItem.hasMultipleLocations());
        hVar.M(fDSItem.hasMultipleParks());
        hVar.I(fDSItem.getKind());
        hVar.V(fDSItem.getStatus());
        hVar.Q(fDSItem.getReservationType());
        hVar.O(fDSItem.hasOverrideTimes());
        hVar.E(fDSItem.getDisplayStartDate());
        hVar.F(fDSItem.getDisplayStartTime());
        hVar.C(fDSItem.getDisplayEndDate());
        hVar.D(fDSItem.getDisplayEndTime());
        hVar.T(fDSItem.getShowStartTime());
        hVar.N(fDSItem.getOperationalDay());
        hVar.U(fDSItem.getSlot());
        hVar.J(fDSItem.isModifiable());
        hVar.B(fDSItem.isCancellable());
        hVar.P(fDSItem.isRecommendation());
        hVar.A(fDSItem.getAssets());
        hVar.G(fDSItem.getExperienceEndsBeforeParkClose());
        hVar.S(fDSItem.getShowStartDateTime());
        hVar.R(fDSItem.getShowEndDateTime());
        this.fdsItemDao.a(hVar);
    }
}
