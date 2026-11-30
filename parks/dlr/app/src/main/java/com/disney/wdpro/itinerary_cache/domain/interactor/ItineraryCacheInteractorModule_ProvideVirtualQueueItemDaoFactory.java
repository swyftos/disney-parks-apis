package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory implements tk0.e<VirtualQueueItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideVirtualQueueItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static VirtualQueueItemDao provideVirtualQueueItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (VirtualQueueItemDao) tk0.i.e(itineraryCacheInteractorModule.provideVirtualQueueItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueItemDao m50get() {
        return provideVirtualQueueItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
