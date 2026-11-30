package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory implements jm0.e<PersonalScheduleItemDao> {
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static PersonalScheduleItemDao providePersonalScheduleItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (PersonalScheduleItemDao) jm0.i.e(itineraryCacheInteractorModule.providePersonalScheduleItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersonalScheduleItemDao m39get() {
        return providePersonalScheduleItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
