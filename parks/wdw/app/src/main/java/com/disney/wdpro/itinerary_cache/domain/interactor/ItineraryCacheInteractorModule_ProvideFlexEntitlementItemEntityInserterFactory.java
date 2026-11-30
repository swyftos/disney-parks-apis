package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideFlexEntitlementItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final jm0.j<FlexEntitlementItemEntityInserter> flexInserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideFlexEntitlementItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<FlexEntitlementItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.flexInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideFlexEntitlementItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<FlexEntitlementItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideFlexEntitlementItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideFlexEntitlementItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideFlexEntitlementItemEntityInserter((FlexEntitlementItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m20get() {
        return provideFlexEntitlementItemEntityInserter(this.module, this.flexInserterProvider.get());
    }
}
