package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.z1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class k1 implements dl0.e<j1> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<z1> resortItemDaoProvider;

    private k1(dl0.j<ItineraryDatabase> jVar, dl0.j<mw.n> jVar2, dl0.j<z1> jVar3) {
        this.databaseProvider = jVar;
        this.guestDaoProvider = jVar2;
        this.resortItemDaoProvider = jVar3;
    }

    public static k1 a(dl0.j<ItineraryDatabase> jVar, dl0.j<mw.n> jVar2, dl0.j<z1> jVar3) {
        return new k1(jVar, jVar2, jVar3);
    }

    public static j1 c(ItineraryDatabase itineraryDatabase, mw.n nVar, z1 z1Var) {
        return new j1(itineraryDatabase, nVar, z1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j1 get() {
        return c((ItineraryDatabase) this.databaseProvider.get(), (mw.n) this.guestDaoProvider.get(), (z1) this.resortItemDaoProvider.get());
    }
}
