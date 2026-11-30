package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideFlexEntitlementItemDaoFactory implements tk0.e<FlexEntitlementItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideFlexEntitlementItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideFlexEntitlementItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideFlexEntitlementItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static FlexEntitlementItemDao provideFlexEntitlementItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (FlexEntitlementItemDao) tk0.i.e(itineraryCacheInteractorModule.provideFlexEntitlementItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlexEntitlementItemDao m19get() {
        return provideFlexEntitlementItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
