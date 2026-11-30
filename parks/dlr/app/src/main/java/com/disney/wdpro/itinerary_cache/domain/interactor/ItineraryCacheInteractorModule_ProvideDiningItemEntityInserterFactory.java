package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final tk0.j<DiningItemEntityInserter> diningItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<DiningItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.diningItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<DiningItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideDiningItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideDiningItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.provideDiningItemEntityInserter((DiningItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m14get() {
        return provideDiningItemEntityInserter(this.module, this.diningItemEntityInserterProvider.get());
    }
}
