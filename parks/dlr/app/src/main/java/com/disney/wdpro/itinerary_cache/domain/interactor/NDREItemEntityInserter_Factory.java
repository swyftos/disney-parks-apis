package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class NDREItemEntityInserter_Factory implements tk0.e<NDREItemEntityInserter> {
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final tk0.j<NDREItemDao> ndreItemDaoProvider;

    private NDREItemEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<NDREItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.ndreItemDaoProvider = jVar3;
    }

    public static NDREItemEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<NDREItemDao> jVar3) {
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
