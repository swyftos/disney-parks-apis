package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideItineraryFacilityItemDaoFactory implements jm0.e<ItineraryFacilityItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideItineraryFacilityItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideItineraryFacilityItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideItineraryFacilityItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static ItineraryFacilityItemDao provideItineraryFacilityItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (ItineraryFacilityItemDao) jm0.i.e(itineraryCacheInteractorModule.provideItineraryFacilityItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryFacilityItemDao m29get() {
        return provideItineraryFacilityItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
