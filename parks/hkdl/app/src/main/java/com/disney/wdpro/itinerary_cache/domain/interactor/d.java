package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<mw.a> diningItemDaoProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;

    private d(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.a> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.diningItemDaoProvider = jVar3;
    }

    public static d a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.a> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(mw.n nVar, mw.l1 l1Var, mw.a aVar) {
        return new c(nVar, l1Var, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (mw.a) this.diningItemDaoProvider.get());
    }
}
