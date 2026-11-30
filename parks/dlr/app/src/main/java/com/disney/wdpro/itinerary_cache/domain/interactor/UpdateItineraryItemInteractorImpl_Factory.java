package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class UpdateItineraryItemInteractorImpl_Factory implements tk0.e<UpdateItineraryItemInteractorImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final tk0.j<ItineraryCacheDao> itineraryCacheDaoProvider;
    private final tk0.j<ItineraryItemEntityInserter> itineraryItemEntityInserterProvider;

    private UpdateItineraryItemInteractorImpl_Factory(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryCacheDao> jVar2, tk0.j<ItineraryDatabase> jVar3, tk0.j<ItineraryItemEntityInserter> jVar4) {
        this.authenticationManagerProvider = jVar;
        this.itineraryCacheDaoProvider = jVar2;
        this.databaseProvider = jVar3;
        this.itineraryItemEntityInserterProvider = jVar4;
    }

    public static UpdateItineraryItemInteractorImpl_Factory create(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryCacheDao> jVar2, tk0.j<ItineraryDatabase> jVar3, tk0.j<ItineraryItemEntityInserter> jVar4) {
        return new UpdateItineraryItemInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static UpdateItineraryItemInteractorImpl newInstance(com.disney.wdpro.httpclient.authentication.f fVar, ItineraryCacheDao itineraryCacheDao, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        return new UpdateItineraryItemInteractorImpl(fVar, itineraryCacheDao, itineraryDatabase, itineraryItemEntityInserter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdateItineraryItemInteractorImpl m63get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (ItineraryDatabase) this.databaseProvider.get(), (ItineraryItemEntityInserter) this.itineraryItemEntityInserterProvider.get());
    }
}
