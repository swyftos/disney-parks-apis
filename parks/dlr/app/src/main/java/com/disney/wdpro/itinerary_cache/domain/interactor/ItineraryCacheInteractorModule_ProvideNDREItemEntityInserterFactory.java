package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideNDREItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<NDREItemEntityInserter> ndreItemEntityInserterProvider;

    private ItineraryCacheInteractorModule_ProvideNDREItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<NDREItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.ndreItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideNDREItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<NDREItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideNDREItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideNDREItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.provideNDREItemEntityInserter((NDREItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m36get() {
        return provideNDREItemEntityInserter(this.module, this.ndreItemEntityInserterProvider.get());
    }
}
