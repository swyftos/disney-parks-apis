package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<PremiumEntitlementItemEntityInserter> premiumInserterProvider;

    private ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<PremiumEntitlementItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.premiumInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<PremiumEntitlementItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePremiumEntitlementItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter providePremiumEntitlementItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.providePremiumEntitlementItemEntityInserter((PremiumEntitlementItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m42get() {
        return providePremiumEntitlementItemEntityInserter(this.module, this.premiumInserterProvider.get());
    }
}
