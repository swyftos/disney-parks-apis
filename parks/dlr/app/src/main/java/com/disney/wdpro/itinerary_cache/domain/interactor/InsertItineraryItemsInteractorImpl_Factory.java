package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class InsertItineraryItemsInteractorImpl_Factory implements tk0.e<InsertItineraryItemsInteractorImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<ItineraryItemEntityInserter> itineraryItemEntityInserterProvider;

    private InsertItineraryItemsInteractorImpl_Factory(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryItemEntityInserter> jVar2) {
        this.authenticationManagerProvider = jVar;
        this.itineraryItemEntityInserterProvider = jVar2;
    }

    public static InsertItineraryItemsInteractorImpl_Factory create(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryItemEntityInserter> jVar2) {
        return new InsertItineraryItemsInteractorImpl_Factory(jVar, jVar2);
    }

    public static InsertItineraryItemsInteractorImpl newInstance(com.disney.wdpro.httpclient.authentication.f fVar, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        return new InsertItineraryItemsInteractorImpl(fVar, itineraryItemEntityInserter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InsertItineraryItemsInteractorImpl m9get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ItineraryItemEntityInserter) this.itineraryItemEntityInserterProvider.get());
    }
}
