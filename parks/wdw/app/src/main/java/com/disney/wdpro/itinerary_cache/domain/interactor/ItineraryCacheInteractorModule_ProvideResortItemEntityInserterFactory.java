package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideResortItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<ResortItemEntityInserter> resortItemEntityInserterProvider;

    private ItineraryCacheInteractorModule_ProvideResortItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ResortItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.resortItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideResortItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ResortItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideResortItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideResortItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideResortItemEntityInserter((ResortItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m46get() {
        return provideResortItemEntityInserter(this.module, this.resortItemEntityInserterProvider.get());
    }
}
