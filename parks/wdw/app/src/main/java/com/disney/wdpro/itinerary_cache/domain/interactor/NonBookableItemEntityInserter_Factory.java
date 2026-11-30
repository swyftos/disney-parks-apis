package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class NonBookableItemEntityInserter_Factory implements jm0.e<NonBookableItemEntityInserter> {
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final jm0.j<NonBookableItemDao> nonBookableItemDaoProvider;

    private NonBookableItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<NonBookableItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.nonBookableItemDaoProvider = jVar3;
    }

    public static NonBookableItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<NonBookableItemDao> jVar3) {
        return new NonBookableItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static NonBookableItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, NonBookableItemDao nonBookableItemDao) {
        return new NonBookableItemEntityInserter(guestDao, itineraryFacilityItemDao, nonBookableItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NonBookableItemEntityInserter m57get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (NonBookableItemDao) this.nonBookableItemDaoProvider.get());
    }
}
