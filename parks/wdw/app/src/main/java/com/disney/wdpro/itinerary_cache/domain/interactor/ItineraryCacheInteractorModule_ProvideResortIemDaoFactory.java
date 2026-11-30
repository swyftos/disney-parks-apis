package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideResortIemDaoFactory implements jm0.e<ResortItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideResortIemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideResortIemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideResortIemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static ResortItemDao provideResortIemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (ResortItemDao) jm0.i.e(itineraryCacheInteractorModule.provideResortIemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortItemDao m45get() {
        return provideResortIemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
