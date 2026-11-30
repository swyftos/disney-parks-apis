package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class r0 extends n0<LineEntitlementItem> {
    private final mw.n1 lineEntitlementItemDao;

    @Inject
    r0(mw.n nVar, mw.l1 l1Var, mw.n1 n1Var) {
        super(nVar, l1Var);
        this.lineEntitlementItemDao = n1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, LineEntitlementItem lineEntitlementItem, sw.g gVar) {
        super.c(str, lineEntitlementItem, gVar);
        sw.t tVar = new sw.t(new uw.f(this.encryptionHelper, lineEntitlementItem.getId()));
        tVar.A(lineEntitlementItem.isAllDay());
        tVar.I(new uw.d(this.encryptionHelper, lineEntitlementItem.getGuestsWithRedemptionsRemaining()));
        tVar.M(lineEntitlementItem.hasMultipleExperiences());
        tVar.N(lineEntitlementItem.hasMultipleLocations());
        tVar.L(lineEntitlementItem.hasMultiDay());
        tVar.O(lineEntitlementItem.hasMultipleParks());
        tVar.J(lineEntitlementItem.getKind());
        tVar.X(lineEntitlementItem.getStatus());
        tVar.S(lineEntitlementItem.getReservationType());
        tVar.Q(lineEntitlementItem.hasOverrideTimes());
        tVar.F(lineEntitlementItem.getDisplayStartDate());
        tVar.G(lineEntitlementItem.getDisplayStartTime());
        tVar.D(lineEntitlementItem.getDisplayEndDate());
        tVar.E(lineEntitlementItem.getDisplayEndTime());
        tVar.V(lineEntitlementItem.getShowStartTime());
        tVar.P(lineEntitlementItem.getOperationalDay());
        tVar.W(lineEntitlementItem.getSlot());
        tVar.K(lineEntitlementItem.isModifiable());
        tVar.C(lineEntitlementItem.isCancellable());
        tVar.R(lineEntitlementItem.isRecommendation());
        tVar.B(lineEntitlementItem.getAssets());
        tVar.H(lineEntitlementItem.getExperienceEndsBeforeParkClose());
        tVar.U(lineEntitlementItem.getShowStartDateTime());
        tVar.T(lineEntitlementItem.getShowEndDateTime());
        this.lineEntitlementItemDao.a(tVar);
    }
}
