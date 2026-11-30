package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory implements jm0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<PersonalScheduleItemEntityInserter> personalScheduleItemEntityInserterProvider;

    private ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<PersonalScheduleItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.personalScheduleItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<PersonalScheduleItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter providePersonalScheduleItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) jm0.i.e(itineraryCacheInteractorModule.providePersonalScheduleItemEntityInserter((PersonalScheduleItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m40get() {
        return providePersonalScheduleItemEntityInserter(this.module, this.personalScheduleItemEntityInserterProvider.get());
    }
}
