package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideNonBookableItemDaoFactory implements jm0.e<NonBookableItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideNonBookableItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideNonBookableItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideNonBookableItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static NonBookableItemDao provideNonBookableItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (NonBookableItemDao) jm0.i.e(itineraryCacheInteractorModule.provideNonBookableItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NonBookableItemDao m37get() {
        return provideNonBookableItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
