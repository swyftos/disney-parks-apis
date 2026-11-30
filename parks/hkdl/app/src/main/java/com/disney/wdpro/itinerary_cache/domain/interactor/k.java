package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<mw.f> fdsItemDaoProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.l1> itineraryFacilityItemDaoProvider;

    private k(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.f> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.fdsItemDaoProvider = jVar3;
    }

    public static k a(dl0.j<mw.n> jVar, dl0.j<mw.l1> jVar2, dl0.j<mw.f> jVar3) {
        return new k(jVar, jVar2, jVar3);
    }

    public static j c(mw.n nVar, mw.l1 l1Var, mw.f fVar) {
        return new j(nVar, l1Var, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l1) this.itineraryFacilityItemDaoProvider.get(), (mw.f) this.fdsItemDaoProvider.get());
    }
}
