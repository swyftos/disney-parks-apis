package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory implements jm0.e<FDSItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static FDSItemDao provideItineraryFDSItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (FDSItemDao) jm0.i.e(itineraryCacheInteractorModule.provideItineraryFDSItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FDSItemDao m27get() {
        return provideItineraryFDSItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
