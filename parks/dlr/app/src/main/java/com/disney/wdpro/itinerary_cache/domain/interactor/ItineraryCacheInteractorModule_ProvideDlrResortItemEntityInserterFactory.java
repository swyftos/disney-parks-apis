package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final tk0.j<DlrResortItemEntityInserter> dlrResortItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<DlrResortItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.dlrResortItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<DlrResortItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideDlrResortItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.provideDlrResortItemEntityInserter((DlrResortItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m16get() {
        return provideDlrResortItemEntityInserter(this.module, this.dlrResortItemEntityInserterProvider.get());
    }
}
