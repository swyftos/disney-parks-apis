package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemDaoFactory implements jm0.e<PremiumEntitlementItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static PremiumEntitlementItemDao providePremiumEntitlementItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (PremiumEntitlementItemDao) jm0.i.e(itineraryCacheInteractorModule.providePremiumEntitlementItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PremiumEntitlementItemDao m41get() {
        return providePremiumEntitlementItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
