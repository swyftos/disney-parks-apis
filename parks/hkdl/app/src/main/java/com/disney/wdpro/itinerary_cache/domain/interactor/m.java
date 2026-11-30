package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.fastpass.FastPassItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class m extends n0<FastPassItem> {
    private final mw.h fastPassItemDao;

    @Inject
    m(mw.n nVar, mw.l1 l1Var, mw.h hVar) {
        super(nVar, l1Var);
        this.fastPassItemDao = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, FastPassItem fastPassItem, sw.g gVar) {
        super.c(str, fastPassItem, gVar);
        sw.i iVar = new sw.i(new uw.f(this.encryptionHelper, fastPassItem.getId()));
        iVar.B(fastPassItem.isAllDay());
        iVar.J(new uw.d(this.encryptionHelper, fastPassItem.getGuestsWithRedemptionsRemaining()));
        iVar.N(fastPassItem.hasMultipleExperiences());
        iVar.O(fastPassItem.hasMultipleLocations());
        iVar.M(fastPassItem.hasMultiDay());
        iVar.P(fastPassItem.hasMultipleParks());
        iVar.Z(fastPassItem.getSubType());
        iVar.K(fastPassItem.getKind());
        iVar.Y(fastPassItem.getStatus());
        iVar.T(fastPassItem.getReservationType());
        iVar.R(fastPassItem.hasOverrideTimes());
        iVar.G(fastPassItem.getDisplayStartDate());
        iVar.H(fastPassItem.getDisplayStartTime());
        iVar.E(fastPassItem.getDisplayEndDate());
        iVar.F(fastPassItem.getDisplayEndTime());
        iVar.W(fastPassItem.getShowStartTime());
        iVar.Q(fastPassItem.getOperationalDay());
        iVar.X(fastPassItem.getSlot());
        iVar.L(fastPassItem.isModifiable());
        iVar.D(fastPassItem.isCancellable());
        iVar.S(fastPassItem.isRecommendation());
        iVar.C(fastPassItem.getAssets());
        iVar.I(fastPassItem.getExperienceEndsBeforeParkClose());
        iVar.V(fastPassItem.getShowStartDateTime());
        iVar.U(fastPassItem.getShowEndDateTime());
        this.fastPassItemDao.a(iVar);
    }
}
