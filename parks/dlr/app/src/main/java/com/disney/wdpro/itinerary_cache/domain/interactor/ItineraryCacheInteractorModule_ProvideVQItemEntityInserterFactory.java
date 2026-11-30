package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideVQItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<VirtualQueueItemEntityInserter> vqItemInserterProvider;

    private ItineraryCacheInteractorModule_ProvideVQItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<VirtualQueueItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.vqItemInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideVQItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<VirtualQueueItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideVQItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideVQItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.provideVQItemEntityInserter((VirtualQueueItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m49get() {
        return provideVQItemEntityInserter(this.module, this.vqItemInserterProvider.get());
    }
}
