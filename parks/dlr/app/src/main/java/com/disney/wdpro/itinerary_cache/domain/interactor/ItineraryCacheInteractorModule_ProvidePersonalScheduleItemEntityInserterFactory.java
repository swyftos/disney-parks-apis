package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory implements tk0.e<BaseItineraryEntityInserter> {
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<PersonalScheduleItemEntityInserter> personalScheduleItemEntityInserterProvider;

    private ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<PersonalScheduleItemEntityInserter> jVar) {
        this.module = itineraryCacheInteractorModule;
        this.personalScheduleItemEntityInserterProvider = jVar;
    }

    public static ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<PersonalScheduleItemEntityInserter> jVar) {
        return new ItineraryCacheInteractorModule_ProvidePersonalScheduleItemEntityInserterFactory(itineraryCacheInteractorModule, jVar);
    }

    public static BaseItineraryEntityInserter providePersonalScheduleItemEntityInserter(ItineraryCacheInteractorModule itineraryCacheInteractorModule, Object obj) {
        return (BaseItineraryEntityInserter) tk0.i.e(itineraryCacheInteractorModule.providePersonalScheduleItemEntityInserter((PersonalScheduleItemEntityInserter) obj));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseItineraryEntityInserter m40get() {
        return providePersonalScheduleItemEntityInserter(this.module, this.personalScheduleItemEntityInserterProvider.get());
    }
}
