package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ResortItemEntityInserter_Factory implements jm0.e<ResortItemEntityInserter> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ResortItemDao> resortItemDaoProvider;

    private ResortItemEntityInserter_Factory(jm0.j<ItineraryDatabase> jVar, jm0.j<GuestDao> jVar2, jm0.j<ResortItemDao> jVar3) {
        this.databaseProvider = jVar;
        this.guestDaoProvider = jVar2;
        this.resortItemDaoProvider = jVar3;
    }

    public static ResortItemEntityInserter_Factory create(jm0.j<ItineraryDatabase> jVar, jm0.j<GuestDao> jVar2, jm0.j<ResortItemDao> jVar3) {
        return new ResortItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static ResortItemEntityInserter newInstance(ItineraryDatabase itineraryDatabase, GuestDao guestDao, ResortItemDao resortItemDao) {
        return new ResortItemEntityInserter(itineraryDatabase, guestDao, resortItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortItemEntityInserter m61get() {
        return newInstance((ItineraryDatabase) this.databaseProvider.get(), (GuestDao) this.guestDaoProvider.get(), (ResortItemDao) this.resortItemDaoProvider.get());
    }
}
