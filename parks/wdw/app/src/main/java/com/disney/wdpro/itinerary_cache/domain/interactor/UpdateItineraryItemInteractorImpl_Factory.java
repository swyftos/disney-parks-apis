package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes5.dex */
public final class UpdateItineraryItemInteractorImpl_Factory implements jm0.e<UpdateItineraryItemInteractorImpl> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final jm0.j<ItineraryCacheDao> itineraryCacheDaoProvider;
    private final jm0.j<ItineraryItemEntityInserter> itineraryItemEntityInserterProvider;

    private UpdateItineraryItemInteractorImpl_Factory(jm0.j<AuthenticationManager> jVar, jm0.j<ItineraryCacheDao> jVar2, jm0.j<ItineraryDatabase> jVar3, jm0.j<ItineraryItemEntityInserter> jVar4) {
        this.authenticationManagerProvider = jVar;
        this.itineraryCacheDaoProvider = jVar2;
        this.databaseProvider = jVar3;
        this.itineraryItemEntityInserterProvider = jVar4;
    }

    public static UpdateItineraryItemInteractorImpl_Factory create(jm0.j<AuthenticationManager> jVar, jm0.j<ItineraryCacheDao> jVar2, jm0.j<ItineraryDatabase> jVar3, jm0.j<ItineraryItemEntityInserter> jVar4) {
        return new UpdateItineraryItemInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static UpdateItineraryItemInteractorImpl newInstance(AuthenticationManager authenticationManager, ItineraryCacheDao itineraryCacheDao, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        return new UpdateItineraryItemInteractorImpl(authenticationManager, itineraryCacheDao, itineraryDatabase, itineraryItemEntityInserter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdateItineraryItemInteractorImpl m63get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (ItineraryDatabase) this.databaseProvider.get(), (ItineraryItemEntityInserter) this.itineraryItemEntityInserterProvider.get());
    }
}
