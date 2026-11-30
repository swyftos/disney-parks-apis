package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class NDREItemEntityInserter_Factory implements jm0.e<NDREItemEntityInserter> {
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final jm0.j<NDREItemDao> ndreItemDaoProvider;

    private NDREItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<NDREItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.ndreItemDaoProvider = jVar3;
    }

    public static NDREItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<NDREItemDao> jVar3) {
        return new NDREItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static NDREItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, NDREItemDao nDREItemDao) {
        return new NDREItemEntityInserter(guestDao, itineraryFacilityItemDao, nDREItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NDREItemEntityInserter m56get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (NDREItemDao) this.ndreItemDaoProvider.get());
    }
}
