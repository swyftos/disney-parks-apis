package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final jm0.j<DlrResortItemEntityInserter> dlrResortItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<DlrResortItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.dlrResortItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<DlrResortItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideDlrResortItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideDlrResortItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideDlrResortItemEntityInserter((DlrResortItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m16get() {
        return provideDlrResortItemEntityInserter(this.module, this.dlrResortItemEntityInserterProvider.get());
    }
}
