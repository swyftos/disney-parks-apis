package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.genie_plus.GeniePlusItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class s extends a<GeniePlusItem> {
    private final mw.l geniePlusItemDao;

    @Inject
    s(mw.n nVar, mw.l lVar) {
        super(nVar);
        this.geniePlusItemDao = lVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(String str, GeniePlusItem geniePlusItem, sw.g gVar) {
        sw.k kVar = new sw.k(new uw.f(this.encryptionHelper, geniePlusItem.getId()));
        kVar.c(geniePlusItem.getFeatures());
        this.geniePlusItemDao.a(kVar);
    }
}
