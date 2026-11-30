package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideItineraryFDSItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final tk0.j<FDSItemEntityInserter> fdsItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideItineraryFDSItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<FDSItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.fdsItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideItineraryFDSItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<FDSItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideItineraryFDSItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideItineraryFDSItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.provideItineraryFDSItemEntityInserter((FDSItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m28get() {
        return provideItineraryFDSItemEntityInserter(this.module, this.fdsItemEntityInserterProvider.get());
    }
}
