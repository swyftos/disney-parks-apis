package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.p1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class v0 implements dl0.e<u0> {
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;
    private final dl0.j<p1> ndreItemDaoProvider;

    private v0(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<p1> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.ndreItemDaoProvider = jVar3;
    }

    public static v0 a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<p1> jVar3) {
        return new v0(jVar, jVar2, jVar3);
    }

    public static u0 c(mw.n nVar, mw.l1 l1Var, p1 p1Var) {
        return new u0(nVar, l1Var, p1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u0 get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (p1) this.ndreItemDaoProvider.get());
    }
}
