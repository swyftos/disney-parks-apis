package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DlrResortItemEntityInserter_Factory implements tk0.e<DlrResortItemEntityInserter> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<DlrResortItemDao> resortItemDaoProvider;

    private DlrResortItemEntityInserter_Factory(tk0.j<ItineraryDatabase> jVar, tk0.j<GuestDao> jVar2, tk0.j<DlrResortItemDao> jVar3) {
        this.databaseProvider = jVar;
        this.guestDaoProvider = jVar2;
        this.resortItemDaoProvider = jVar3;
    }

    public static DlrResortItemEntityInserter_Factory create(tk0.j<ItineraryDatabase> jVar, tk0.j<GuestDao> jVar2, tk0.j<DlrResortItemDao> jVar3) {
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
