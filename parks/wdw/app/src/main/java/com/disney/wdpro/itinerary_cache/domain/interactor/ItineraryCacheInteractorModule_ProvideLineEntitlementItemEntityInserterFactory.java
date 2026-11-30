package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideLineEntitlementItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final jm0.j<LineEntitlementItemEntityInserter> lineEntitlementItemEntityInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideLineEntitlementItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<LineEntitlementItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.lineEntitlementItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideLineEntitlementItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<LineEntitlementItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideLineEntitlementItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideLineEntitlementItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideLineEntitlementItemEntityInserter((LineEntitlementItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m32get() {
        return provideLineEntitlementItemEntityInserter(this.module, this.lineEntitlementItemEntityInserterProvider.get());
    }
}
