package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideItineraryResponseDaoFactory implements jm0.e<ItineraryResponseDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvideItineraryResponseDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvideItineraryResponseDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvideItineraryResponseDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static ItineraryResponseDao provideItineraryResponseDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (ItineraryResponseDao) jm0.i.e(itineraryCacheInteractorModule.provideItineraryResponseDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryResponseDao m30get() {
        return provideItineraryResponseDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
