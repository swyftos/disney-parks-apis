package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideFastPassItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final tk0.j<FastPassItemEntityInserter> fastPassItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideFastPassItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<FastPassItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.fastPassItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideFastPassItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<FastPassItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideFastPassItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideFastPassItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.provideFastPassItemEntityInserter((FastPassItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m18get() {
        return provideFastPassItemEntityInserter(this.module, this.fastPassItemEntityInserterProvider.get());
    }
}
