package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideGuestDaoFactory implements jm0.e<GuestDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideGuestDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideGuestDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideGuestDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static GuestDao provideGuestDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (GuestDao) jm0.i.e(itineraryCacheInteractorModule.provideGuestDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestDao m23get() {
        return provideGuestDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
