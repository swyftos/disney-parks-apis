package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideNDREItemDaoFactory implements tk0.e<NDREItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideNDREItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideNDREItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideNDREItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static NDREItemDao provideNDREItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (NDREItemDao) tk0.i.e(itineraryCacheInteractorModule.provideNDREItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NDREItemDao m35get() {
        return provideNDREItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
