package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideItineraryDatabaseFactory implements tk0.e<ItineraryDatabase> {
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideItineraryDatabaseFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule) {
        this.module = itineraryCacheInteractorModule;
    }

    public static ItineraryCacheInteractorModule_ProvideItineraryDatabaseFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule) {
        return new ItineraryCacheInteractorModule_ProvideItineraryDatabaseFactory(itineraryCacheInteractorModule);
    }

    public static ItineraryDatabase provideItineraryDatabase(ItineraryCacheInteractorModule itineraryCacheInteractorModule) {
        return (ItineraryDatabase) tk0.i.e(itineraryCacheInteractorModule.provideItineraryDatabase());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryDatabase m26get() {
        return provideItineraryDatabase(this.module);
    }
}
