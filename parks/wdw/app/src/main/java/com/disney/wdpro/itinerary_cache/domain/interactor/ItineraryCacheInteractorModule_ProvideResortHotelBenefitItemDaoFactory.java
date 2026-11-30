package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideResortHotelBenefitItemDaoFactory implements jm0.e<ResortHotelBenefitItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideResortHotelBenefitItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideResortHotelBenefitItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideResortHotelBenefitItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static ResortHotelBenefitItemDao provideResortHotelBenefitItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (ResortHotelBenefitItemDao) jm0.i.e(itineraryCacheInteractorModule.provideResortHotelBenefitItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortHotelBenefitItemDao m44get() {
        return provideResortHotelBenefitItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
