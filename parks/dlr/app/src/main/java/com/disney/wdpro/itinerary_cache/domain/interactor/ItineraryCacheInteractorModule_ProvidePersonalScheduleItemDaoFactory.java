package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory implements tk0.e<PersonalScheduleItemDao> {
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final ItineraryCacheInteractorModule module;

    private ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.databaseProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ItineraryDatabase> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePersonalScheduleItemDaoFactory(itineraryCacheInteractorModule, jVar);
    }

    public static PersonalScheduleItemDao providePersonalScheduleItemDao(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ItineraryDatabase itineraryDatabase) {
        return (PersonalScheduleItemDao) tk0.i.e(itineraryCacheInteractorModule.providePersonalScheduleItemDao(itineraryDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersonalScheduleItemDao m39get() {
        return providePersonalScheduleItemDao(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
