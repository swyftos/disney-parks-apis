package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.h2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class m1 extends n0<VirtualQueueItem> {
    private final h2 vqDao;

    @Inject
    m1(mw.n nVar, mw.l1 l1Var, h2 h2Var) {
        super(nVar, l1Var);
        this.vqDao = h2Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(String str, VirtualQueueItem virtualQueueItem, sw.g gVar) {
        super.c(str, virtualQueueItem, gVar);
        sw.a0 a0Var = new sw.a0(new uw.f(this.encryptionHelper, virtualQueueItem.getId()));
        a0Var.o(virtualQueueItem.getStatus());
        a0Var.i(virtualQueueItem.getBoardingGroup());
        a0Var.l(virtualQueueItem.getLineWaitTime());
        a0Var.k(virtualQueueItem.getExpectedSummoningTime());
        a0Var.j(virtualQueueItem.getContentId());
        a0Var.n(virtualQueueItem.isRedeemWithBarcode());
        a0Var.m(virtualQueueItem.getQueueId());
        this.vqDao.a(a0Var);
    }
}
