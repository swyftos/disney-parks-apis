package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.h2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class n1 implements dl0.e<m1> {
    private final dl0.j<h2> fdsItemDaoProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;

    private n1(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<h2> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.fdsItemDaoProvider = jVar3;
    }

    public static n1 a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<h2> jVar3) {
        return new n1(jVar, jVar2, jVar3);
    }

    public static m1 c(mw.n nVar, mw.l1 l1Var, h2 h2Var) {
        return new m1(nVar, l1Var, h2Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m1 get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (h2) this.fdsItemDaoProvider.get());
    }
}
