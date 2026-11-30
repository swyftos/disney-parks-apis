package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class q implements dl0.e<p> {
    private final dl0.j<mw.j> flexEntitlementItemDaoProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;

    private q(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.j> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.flexEntitlementItemDaoProvider = jVar3;
    }

    public static q a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.j> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(mw.n nVar, mw.l1 l1Var, mw.j jVar) {
        return new p(nVar, l1Var, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (mw.j) this.flexEntitlementItemDaoProvider.get());
    }
}
