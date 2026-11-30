package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final jm0.j<DiningItemEntityInserter> diningItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<DiningItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.diningItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<DiningItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideDiningItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideDiningItemEntityInserter((DiningItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m14get() {
        return provideDiningItemEntityInserter(this.module, this.diningItemEntityInserterProvider.get());
    }
}
