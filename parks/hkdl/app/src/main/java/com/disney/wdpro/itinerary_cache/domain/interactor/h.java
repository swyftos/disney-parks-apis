package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class h implements dl0.e<g> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<mw.c> resortItemDaoProvider;

    private h(dl0.j<ItineraryDatabase> jVar, dl0.j<mw.n> jVar2, dl0.j<mw.c> jVar3) {
        this.databaseProvider = jVar;
        this.guestDaoProvider = jVar2;
        this.resortItemDaoProvider = jVar3;
    }

    public static h a(dl0.j<ItineraryDatabase> jVar, dl0.j<mw.n> jVar2, dl0.j<mw.c> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static g c(ItineraryDatabase itineraryDatabase, mw.n nVar, mw.c cVar) {
        return new g(itineraryDatabase, nVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((ItineraryDatabase) this.databaseProvider.get(), (mw.n) this.guestDaoProvider.get(), (mw.c) this.resortItemDaoProvider.get());
    }
}
