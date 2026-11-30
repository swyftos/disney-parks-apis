package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.v1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class e1 implements dl0.e<d1> {
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;
    private final dl0.j<v1> premiumEntitlementItemDaoProvider;

    private e1(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<v1> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.premiumEntitlementItemDaoProvider = jVar3;
    }

    public static e1 a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<v1> jVar3) {
        return new e1(jVar, jVar2, jVar3);
    }

    public static d1 c(mw.n nVar, mw.l1 l1Var, v1 v1Var) {
        return new d1(nVar, l1Var, v1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d1 get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (v1) this.premiumEntitlementItemDaoProvider.get());
    }
}
