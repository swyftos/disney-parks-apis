package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class FDSItemEntityInserter_Factory implements jm0.e<FDSItemEntityInserter> {
    private final jm0.j<FDSItemDao> fdsItemDaoProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;

    private FDSItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<FDSItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.fdsItemDaoProvider = jVar3;
    }

    public static FDSItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<FDSItemDao> jVar3) {
        return new FDSItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static FDSItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, FDSItemDao fDSItemDao) {
        return new FDSItemEntityInserter(guestDao, itineraryFacilityItemDao, fDSItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FDSItemEntityInserter m5get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (FDSItemDao) this.fdsItemDaoProvider.get());
    }
}
