package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory implements jm0.e<VirtualQueueItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static VirtualQueueItemDao provideVirtualQueueItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (VirtualQueueItemDao) jm0.i.e(itineraryCacheInteractorModule.provideVirtualQueueItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueItemDao m50get() {
        return provideVirtualQueueItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
