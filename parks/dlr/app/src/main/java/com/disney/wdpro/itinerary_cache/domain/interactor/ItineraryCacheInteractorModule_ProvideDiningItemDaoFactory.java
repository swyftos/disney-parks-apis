package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideDiningItemDaoFactory implements tk0.e<DiningItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideDiningItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideDiningItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideDiningItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static DiningItemDao provideDiningItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (DiningItemDao) tk0.i.e(itineraryCacheInteractorModule.provideDiningItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningItemDao m13get() {
        return provideDiningItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
