package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueItemEntityInserter_Factory implements jm0.e<VirtualQueueItemEntityInserter> {
    private final jm0.j<VirtualQueueItemDao> fdsItemDaoProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryFacilityItemDao> itineraryFacilityItemDaoProvider;

    private VirtualQueueItemEntityInserter_Factory(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<VirtualQueueItemDao> jVar3) {
        this.guestDaoProvider = jVar;
        this.itineraryFacilityItemDaoProvider = jVar2;
        this.fdsItemDaoProvider = jVar3;
    }

    public static VirtualQueueItemEntityInserter_Factory create(jm0.j<GuestDao> jVar, jm0.j<ItineraryFacilityItemDao> jVar2, jm0.j<VirtualQueueItemDao> jVar3) {
        return new VirtualQueueItemEntityInserter_Factory(jVar, jVar2, jVar3);
    }

    public static VirtualQueueItemEntityInserter newInstance(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, VirtualQueueItemDao virtualQueueItemDao) {
        return new VirtualQueueItemEntityInserter(guestDao, itineraryFacilityItemDao, virtualQueueItemDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueItemEntityInserter m64get() {
        return newInstance((GuestDao) this.guestDaoProvider.get(), (ItineraryFacilityItemDao) this.itineraryFacilityItemDaoProvider.get(), (VirtualQueueItemDao) this.fdsItemDaoProvider.get());
    }
}
