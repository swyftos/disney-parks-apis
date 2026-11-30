package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FastPassItemEntityInserter_Factory implements tk0.e<FastPassItemEntityInserter> {
    private final tk0.j<FastPassItemDao> fastPassItemDaoProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;

    private FastPassItemEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<FastPassItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.fastPassItemDaoProvider = jVar3;
    }

    public static FastPassItemEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<FastPassItemDao> jVar3) {
        return new FastPassItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static FastPassItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, FastPassItemDao fastPassItemDao) {
        return new FastPassItemEntityInserter(guestDao, itineraryFacilityItemDao, fastPassItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FastPassItemEntityInserter m6get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (FastPassItemDao) this.fastPassItemDaoProvider.get());
    }
}
