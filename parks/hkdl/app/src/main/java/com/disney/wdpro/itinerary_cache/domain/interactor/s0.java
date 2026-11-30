package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class s0 implements dl0.e<r0> {
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;
    private final dl0.j<mw.n1> lineEntitlementItemDaoProvider;

    private s0(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.n1> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.lineEntitlementItemDaoProvider = jVar3;
    }

    public static s0 a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.n1> jVar3) {
        return new s0(jVar, jVar2, jVar3);
    }

    public static r0 c(mw.n nVar, mw.l1 l1Var, mw.n1 n1Var) {
        return new r0(nVar, l1Var, n1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r0 get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (mw.n1) this.lineEntitlementItemDaoProvider.get());
    }
}
