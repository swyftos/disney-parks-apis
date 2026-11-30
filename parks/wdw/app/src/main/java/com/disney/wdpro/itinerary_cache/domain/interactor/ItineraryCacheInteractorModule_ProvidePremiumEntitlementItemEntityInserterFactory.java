package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<PremiumEntitlementItemEntityInserter> premiumInserterProvider;

    private ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<PremiumEntitlementItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.premiumInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<PremiumEntitlementItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter providePremiumEntitlementItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.providePremiumEntitlementItemEntityInserter((PremiumEntitlementItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m42get() {
        return providePremiumEntitlementItemEntityInserter(this.module, this.premiumInserterProvider.get());
    }
}
