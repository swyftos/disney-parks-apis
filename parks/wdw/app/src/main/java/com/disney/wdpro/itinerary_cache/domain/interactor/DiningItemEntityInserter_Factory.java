package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class DiningItemEntityInserter_Factory implements jm0.e<DiningItemEntityInserter> {
    private final jm0.j<DiningItemDao> diningItemDaoProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;

    private DiningItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<DiningItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.diningItemDaoProvider = jVar3;
    }

    public static DiningItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<DiningItemDao> jVar3) {
        return new DiningItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static DiningItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, DiningItemDao diningItemDao) {
        return new DiningItemEntityInserter(guestDao, itineraryFacilityItemDao, diningItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningItemEntityInserter m3get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (DiningItemDao) this.diningItemDaoProvider.get());
    }
}
