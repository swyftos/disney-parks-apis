package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class LineEntitlementItemEntityInserter_Factory implements jm0.e<LineEntitlementItemEntityInserter> {
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;
    private final jm0.j<LineEntitlementItemDao> lineEntitlementItemDaoProvider;

    private LineEntitlementItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<LineEntitlementItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.lineEntitlementItemDaoProvider = jVar3;
    }

    public static LineEntitlementItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<LineEntitlementItemDao> jVar3) {
        return new LineEntitlementItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static LineEntitlementItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, LineEntitlementItemDao lineEntitlementItemDao) {
        return new LineEntitlementItemEntityInserter(guestDao, itineraryFacilityItemDao, lineEntitlementItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LineEntitlementItemEntityInserter m53get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (LineEntitlementItemDao) this.lineEntitlementItemDaoProvider.get());
    }
}
