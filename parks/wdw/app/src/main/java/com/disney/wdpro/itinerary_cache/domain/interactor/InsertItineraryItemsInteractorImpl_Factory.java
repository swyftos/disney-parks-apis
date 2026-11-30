package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes5.dex */
public final class InsertItineraryItemsInteractorImpl_Factory implements jm0.e<InsertItineraryItemsInteractorImpl> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<ItineraryItemEntityInserter> itineraryItemEntityInserterProvider;

    private InsertItineraryItemsInteractorImpl_Factory(jm0.j<AuthenticationManager> jVar, jm0.j<ItineraryItemEntityInserter> jVar2) {
        this.authenticationManagerProvider = jVar;
        this.itineraryItemEntityInserterProvider = jVar2;
    }

    public static InsertItineraryItemsInteractorImpl_Factory create(jm0.j<AuthenticationManager> jVar, jm0.j<ItineraryItemEntityInserter> jVar2) {
        return new InsertItineraryItemsInteractorImpl_Factory(jVar, jVar2);
    }

    public static InsertItineraryItemsInteractorImpl newInstance(AuthenticationManager authenticationManager, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        return new InsertItineraryItemsInteractorImpl(authenticationManager, itineraryItemEntityInserter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InsertItineraryItemsInteractorImpl m9get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (ItineraryItemEntityInserter) this.itineraryItemEntityInserterProvider.get());
    }
}
