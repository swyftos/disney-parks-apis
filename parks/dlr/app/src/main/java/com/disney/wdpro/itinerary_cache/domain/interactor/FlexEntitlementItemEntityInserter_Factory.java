package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FlexEntitlementItemEntityInserter_Factory implements tk0.e<FlexEntitlementItemEntityInserter> {
    private final tk0.j<FlexEntitlementItemDao> flexEntitlementItemDaoProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;

    private FlexEntitlementItemEntityInserter_Factory(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<FlexEntitlementItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.flexEntitlementItemDaoProvider = jVar3;
    }

    public static FlexEntitlementItemEntityInserter_Factory create(tk0.j<GuestDao> jVar, tk0.j<ItineraryFacilityItemDao> jVar2, tk0.j<FlexEntitlementItemDao> jVar3) {
        return new FlexEntitlementItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static FlexEntitlementItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, FlexEntitlementItemDao flexEntitlementItemDao) {
        return new FlexEntitlementItemEntityInserter(guestDao, itineraryFacilityItemDao, flexEntitlementItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlexEntitlementItemEntityInserter m7get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (FlexEntitlementItemDao) this.flexEntitlementItemDaoProvider.get());
    }
}
