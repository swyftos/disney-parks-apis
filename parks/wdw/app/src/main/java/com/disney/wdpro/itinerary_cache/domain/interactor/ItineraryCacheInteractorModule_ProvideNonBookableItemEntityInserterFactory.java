package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideNonBookableItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<NonBookableItemEntityInserter> nonBookableItemEntityInserterProvider;

    private ItineraryCacheInteractorModule_ProvideNonBookableItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<NonBookableItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.nonBookableItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideNonBookableItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<NonBookableItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideNonBookableItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideNonBookableItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideNonBookableItemEntityInserter((NonBookableItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m38get() {
        return provideNonBookableItemEntityInserter(this.module, this.nonBookableItemEntityInserterProvider.get());
    }
}
