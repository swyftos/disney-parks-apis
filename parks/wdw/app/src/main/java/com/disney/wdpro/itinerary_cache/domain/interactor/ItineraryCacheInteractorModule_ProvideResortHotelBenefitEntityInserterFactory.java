package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideResortHotelBenefitEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final jm0.j<ResortHotelBenefitEntityInserter> inserterProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideResortHotelBenefitEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ResortHotelBenefitEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.inserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideResortHotelBenefitEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ResortHotelBenefitEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvideResortHotelBenefitEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter provideResortHotelBenefitEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.provideResortHotelBenefitEntityInserter((ResortHotelBenefitEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m43get() {
        return provideResortHotelBenefitEntityInserter(this.module, this.inserterProvider.get());
    }
}
