package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.p1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class u0 extends n0<NDREItem> {
    private final p1 ndreItemDao;

    @Inject
    u0(mw.n nVar, mw.l1 l1Var, p1 p1Var) {
        super(nVar, l1Var);
        this.ndreItemDao = p1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, NDREItem nDREItem, sw.g gVar) {
        super.c(str, nDREItem, gVar);
        sw.u uVar = new sw.u(new uw.f(this.encryptionHelper, nDREItem.getId()));
        uVar.d(new uw.f(this.encryptionHelper, nDREItem.getConfirmationNumber()));
        uVar.e(nDREItem.isCreditCardGuaranteed());
        this.ndreItemDao.a(uVar);
    }
}
