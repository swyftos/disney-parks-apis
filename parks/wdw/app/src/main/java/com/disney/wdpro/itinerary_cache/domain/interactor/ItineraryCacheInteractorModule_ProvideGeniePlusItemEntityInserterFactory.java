package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideGeniePlusItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final jm0.j<GeniePlusItemEntityInserter> geniePlusItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideGeniePlusItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<GeniePlusItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.geniePlusItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideGeniePlusItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<GeniePlusItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideGeniePlusItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideGeniePlusItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideGeniePlusItemEntityInserter((GeniePlusItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m22get() {
        return provideGeniePlusItemEntityInserter(this.module, this.geniePlusItemEntityInserterProvider.get());
    }
}
