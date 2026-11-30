package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DiningItemEntityInserter_Factory implements tk0.e<DiningItemEntityInserter> {
    private final tk0.j<DiningItemDao> diningItemDaoProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;

    private DiningItemEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<DiningItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.diningItemDaoProvider = jVar3;
    }

    public static DiningItemEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<DiningItemDao> jVar3) {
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
