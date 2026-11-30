package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory implements tk0.e<LineEntitlementItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideLineEntitlementItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static LineEntitlementItemDao provideLineEntitlementItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (LineEntitlementItemDao) tk0.i.e(itineraryCacheInteractorModule.provideLineEntitlementItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LineEntitlementItemDao m31get() {
        return provideLineEntitlementItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
