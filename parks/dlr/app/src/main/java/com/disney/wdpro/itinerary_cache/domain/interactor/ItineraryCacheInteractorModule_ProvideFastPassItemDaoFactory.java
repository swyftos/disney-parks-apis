package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideFastPassItemDaoFactory implements tk0.e<FastPassItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideFastPassItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideFastPassItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideFastPassItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static FastPassItemDao provideFastPassItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (FastPassItemDao) tk0.i.e(itineraryCacheInteractorModule.provideFastPassItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FastPassItemDao m17get() {
        return provideFastPassItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
