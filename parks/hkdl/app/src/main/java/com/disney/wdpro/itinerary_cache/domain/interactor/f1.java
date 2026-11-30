package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.x1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class f1 extends n0<ResortHotelBenefitItem> {
    private final x1 resortHotelBenefitItemDao;

    @Inject
    f1(mw.n nVar, mw.l1 l1Var, x1 x1Var) {
        super(nVar, l1Var);
        this.resortHotelBenefitItemDao = x1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, ResortHotelBenefitItem resortHotelBenefitItem, sw.g gVar) {
        super.c(str, resortHotelBenefitItem, gVar);
        sw.y yVar = new sw.y(new uw.f(this.encryptionHelper, resortHotelBenefitItem.getId()));
        yVar.A(resortHotelBenefitItem.isAllDay());
        yVar.I(new uw.d(this.encryptionHelper, resortHotelBenefitItem.getGuestsWithRedemptionsRemaining()));
        yVar.M(resortHotelBenefitItem.hasMultipleExperiences());
        yVar.N(resortHotelBenefitItem.hasMultipleLocations());
        yVar.L(resortHotelBenefitItem.hasMultiDay());
        yVar.O(resortHotelBenefitItem.hasMultipleParks());
        yVar.J(resortHotelBenefitItem.getKind());
        yVar.X(resortHotelBenefitItem.getStatus());
        yVar.S(resortHotelBenefitItem.getReservationType());
        yVar.Q(resortHotelBenefitItem.hasOverrideTimes());
        yVar.F(resortHotelBenefitItem.getDisplayStartDate());
        yVar.G(resortHotelBenefitItem.getDisplayStartTime());
        yVar.D(resortHotelBenefitItem.getDisplayEndDate());
        yVar.E(resortHotelBenefitItem.getDisplayEndTime());
        yVar.V(resortHotelBenefitItem.getShowStartTime());
        yVar.P(resortHotelBenefitItem.getOperationalDay());
        yVar.W(resortHotelBenefitItem.getSlot());
        yVar.K(resortHotelBenefitItem.isModifiable());
        yVar.C(resortHotelBenefitItem.isCancellable());
        yVar.R(resortHotelBenefitItem.isRecommendation());
        yVar.B(resortHotelBenefitItem.getAssets());
        yVar.H(resortHotelBenefitItem.getExperienceEndsBeforeParkClose());
        yVar.U(resortHotelBenefitItem.getShowStartDateTime());
        yVar.T(resortHotelBenefitItem.getShowEndDateTime());
        this.resortHotelBenefitItemDao.a(yVar);
    }
}
