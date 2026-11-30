package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory implements tk0.e<FDSItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideItineraryFDSItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static FDSItemDao provideItineraryFDSItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (FDSItemDao) tk0.i.e(itineraryCacheInteractorModule.provideItineraryFDSItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FDSItemDao m27get() {
        return provideItineraryFDSItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
