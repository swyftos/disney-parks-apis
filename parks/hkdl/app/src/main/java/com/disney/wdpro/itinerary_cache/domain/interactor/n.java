package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class n implements dl0.e<m> {
    private final dl0.j<mw.h> fastPassItemDaoProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;

    private n(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.h> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.fastPassItemDaoProvider = jVar3;
    }

    public static n a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.h> jVar3) {
        return new n(jVar, jVar2, jVar3);
    }

    public static m c(mw.n nVar, mw.l1 l1Var, mw.h hVar) {
        return new m(nVar, l1Var, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (mw.h) this.fastPassItemDaoProvider.get());
    }
}
