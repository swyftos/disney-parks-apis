package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.r1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class x0 extends n0<NonBookableItem> {
    private final r1 nonBookableItemDao;

    @Inject
    x0(mw.n nVar, mw.l1 l1Var, r1 r1Var) {
        super(nVar, l1Var);
        this.nonBookableItemDao = r1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, NonBookableItem nonBookableItem, sw.g gVar) {
        super.c(str, nonBookableItem, gVar);
        sw.v vVar = new sw.v(new uw.f(this.encryptionHelper, nonBookableItem.getId()));
        vVar.g(nonBookableItem.getSubType());
        vVar.e(nonBookableItem.getEntitlementName());
        vVar.f(nonBookableItem.isMobileOrderAvailable());
        this.nonBookableItemDao.a(vVar);
    }
}
