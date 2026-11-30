package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.dining.DiningItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class c extends n0<DiningItem> {
    private final mw.a diningItemDao;

    @Inject
    c(mw.n nVar, mw.l1 l1Var, mw.a aVar) {
        super(nVar, l1Var);
        this.diningItemDao = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, DiningItem diningItem, sw.g gVar) {
        super.c(str, diningItem, gVar);
        sw.d dVar = new sw.d(new uw.f(this.encryptionHelper, diningItem.getId()));
        dVar.m(new uw.f(this.encryptionHelper, diningItem.getConfirmationNumber()));
        dVar.n(diningItem.isCreditCardGuaranteed());
        dVar.q(new uw.b(this.encryptionHelper, diningItem.isHasAllergies()));
        dVar.r(new uw.b(this.encryptionHelper, diningItem.isHasSpecialRequests()));
        dVar.s(diningItem.getMealPeriod());
        dVar.p(diningItem.getDiningAsset());
        dVar.o(diningItem.getAddOns());
        dVar.u(diningItem.getSpecialRequests());
        dVar.l(diningItem.getAllergies());
        dVar.t(diningItem.getPrepaid());
        this.diningItemDao.a(dVar);
    }
}
