package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.line_entitlement.PremiumEntitlementItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.v1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class d1 extends n0<PremiumEntitlementItem> {
    private final v1 premiumEntitlementItemDao;

    @Inject
    d1(mw.n nVar, mw.l1 l1Var, v1 v1Var) {
        super(nVar, l1Var);
        this.premiumEntitlementItemDao = v1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, PremiumEntitlementItem premiumEntitlementItem, sw.g gVar) {
        super.c(str, premiumEntitlementItem, gVar);
        sw.x xVar = new sw.x(new uw.f(this.encryptionHelper, premiumEntitlementItem.getId()));
        xVar.A(premiumEntitlementItem.isAllDay());
        xVar.I(new uw.d(this.encryptionHelper, premiumEntitlementItem.getGuestsWithRedemptionsRemaining()));
        xVar.M(premiumEntitlementItem.hasMultipleExperiences());
        xVar.N(premiumEntitlementItem.hasMultipleLocations());
        xVar.L(premiumEntitlementItem.hasMultiDay());
        xVar.O(premiumEntitlementItem.hasMultipleParks());
        xVar.J(premiumEntitlementItem.getKind());
        xVar.X(premiumEntitlementItem.getStatus());
        xVar.S(premiumEntitlementItem.getReservationType());
        xVar.Q(premiumEntitlementItem.hasOverrideTimes());
        xVar.F(premiumEntitlementItem.getDisplayStartDate());
        xVar.G(premiumEntitlementItem.getDisplayStartTime());
        xVar.D(premiumEntitlementItem.getDisplayEndDate());
        xVar.E(premiumEntitlementItem.getDisplayEndTime());
        xVar.V(premiumEntitlementItem.getShowStartTime());
        xVar.P(premiumEntitlementItem.getOperationalDay());
        xVar.W(premiumEntitlementItem.getSlot());
        xVar.K(premiumEntitlementItem.isModifiable());
        xVar.C(premiumEntitlementItem.isCancellable());
        xVar.R(premiumEntitlementItem.isRecommendation());
        xVar.B(premiumEntitlementItem.getAssets());
        xVar.H(premiumEntitlementItem.getExperienceEndsBeforeParkClose());
        xVar.U(premiumEntitlementItem.getShowStartDateTime());
        xVar.T(premiumEntitlementItem.getShowEndDateTime());
        this.premiumEntitlementItemDao.a(xVar);
    }
}
