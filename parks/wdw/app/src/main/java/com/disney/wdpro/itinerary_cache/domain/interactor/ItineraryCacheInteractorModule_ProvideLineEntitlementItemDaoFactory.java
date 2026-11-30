package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory implements jm0.e<LineEntitlementItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static LineEntitlementItemDao provideLineEntitlementItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (LineEntitlementItemDao) jm0.i.e(itineraryCacheInteractorModule.provideLineEntitlementItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LineEntitlementItemDao m31get() {
        return provideLineEntitlementItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
