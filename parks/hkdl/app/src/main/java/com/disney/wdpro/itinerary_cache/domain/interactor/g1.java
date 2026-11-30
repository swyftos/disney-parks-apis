package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.x1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class g1 implements dl0.e<f1> {
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;
    private final dl0.j<x1> resortHotelBenefitItemDaoProvider;

    private g1(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<x1> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.resortHotelBenefitItemDaoProvider = jVar3;
    }

    public static g1 a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<x1> jVar3) {
        return new g1(jVar, jVar2, jVar3);
    }

    public static f1 c(mw.n nVar, mw.l1 l1Var, x1 x1Var) {
        return new f1(nVar, l1Var, x1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f1 get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (x1) this.resortHotelBenefitItemDaoProvider.get());
    }
}
