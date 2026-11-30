package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.r1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class y0 implements dl0.e<x0> {
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;
    private final dl0.j<r1> nonBookableItemDaoProvider;

    private y0(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<r1> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.nonBookableItemDaoProvider = jVar3;
    }

    public static y0 a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<r1> jVar3) {
        return new y0(jVar, jVar2, jVar3);
    }

    public static x0 c(mw.n nVar, mw.l1 l1Var, r1 r1Var) {
        return new x0(nVar, l1Var, r1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x0 get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (r1) this.nonBookableItemDaoProvider.get());
    }
}
