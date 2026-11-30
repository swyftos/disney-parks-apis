package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.line_entitlement.FlexEntitlementItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class p extends n0<FlexEntitlementItem> {
    private final mw.j flexEntitlementItemDao;

    @Inject
    p(mw.n nVar, mw.l1 l1Var, mw.j jVar) {
        super(nVar, l1Var);
        this.flexEntitlementItemDao = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, FlexEntitlementItem flexEntitlementItem, sw.g gVar) {
        super.c(str, flexEntitlementItem, gVar);
        sw.j jVar = new sw.j(new uw.f(this.encryptionHelper, flexEntitlementItem.getId()));
        jVar.A(flexEntitlementItem.isAllDay());
        jVar.I(new uw.d(this.encryptionHelper, flexEntitlementItem.getGuestsWithRedemptionsRemaining()));
        jVar.M(flexEntitlementItem.hasMultipleExperiences());
        jVar.N(flexEntitlementItem.hasMultipleLocations());
        jVar.L(flexEntitlementItem.hasMultiDay());
        jVar.O(flexEntitlementItem.hasMultipleParks());
        jVar.J(flexEntitlementItem.getKind());
        jVar.X(flexEntitlementItem.getStatus());
        jVar.S(flexEntitlementItem.getReservationType());
        jVar.Q(flexEntitlementItem.hasOverrideTimes());
        jVar.F(flexEntitlementItem.getDisplayStartDate());
        jVar.G(flexEntitlementItem.getDisplayStartTime());
        jVar.D(flexEntitlementItem.getDisplayEndDate());
        jVar.E(flexEntitlementItem.getDisplayEndTime());
        jVar.V(flexEntitlementItem.getShowStartTime());
        jVar.P(flexEntitlementItem.getOperationalDay());
        jVar.W(flexEntitlementItem.getSlot());
        jVar.K(flexEntitlementItem.isModifiable());
        jVar.C(flexEntitlementItem.isCancellable());
        jVar.R(flexEntitlementItem.isRecommendation());
        jVar.B(flexEntitlementItem.getAssets());
        jVar.H(flexEntitlementItem.getExperienceEndsBeforeParkClose());
        jVar.U(flexEntitlementItem.getShowStartDateTime());
        jVar.T(flexEntitlementItem.getShowEndDateTime());
        this.flexEntitlementItemDao.a(jVar);
    }
}
