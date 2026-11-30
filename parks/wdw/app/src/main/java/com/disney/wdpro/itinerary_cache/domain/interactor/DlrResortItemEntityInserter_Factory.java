package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class DlrResortItemEntityInserter_Factory implements jm0.e<DlrResortItemEntityInserter> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<DlrResortItemDao> resortItemDaoProvider;

    private DlrResortItemEntityInserter_Factory(jm0.j<ItineraryDatabase> jVar, jm0.j<GuestDao> jVar2, jm0.j<DlrResortItemDao> jVar3) {
        this.databaseProvider = jVar;
        this.guestDaoProvider = jVar2;
        this.resortItemDaoProvider = jVar3;
    }

    public static DlrResortItemEntityInserter_Factory create(jm0.j<ItineraryDatabase> jVar, jm0.j<GuestDao> jVar2, jm0.j<DlrResortItemDao> jVar3) {
        return new DlrResortItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static DlrResortItemEntityInserter newInstance(ItineraryDatabase itineraryDatabase, GuestDao guestDao, DlrResortItemDao dlrResortItemDao) {
        return new DlrResortItemEntityInserter(itineraryDatabase, guestDao, dlrResortItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DlrResortItemEntityInserter m4get() {
        return newInstance((ItineraryDatabase) this.databaseProvider.get(), (GuestDao) this.guestDaoProvider.get(), (DlrResortItemDao) this.resortItemDaoProvider.get());
    }
}
