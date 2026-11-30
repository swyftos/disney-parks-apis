package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class CleanCacheInteractorImpl_Factory implements tk0.e<CleanCacheInteractorImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ItineraryDatabase> databaseProvider;
    private final tk0.j<GuestDao> guestDaoProvider;
    private final tk0.j<ItineraryCacheDao> itineraryCacheDaoProvider;

    private CleanCacheInteractorImpl_Factory(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryDatabase> jVar2, tk0.j<ItineraryCacheDao> jVar3, tk0.j<GuestDao> jVar4, tk0.j<Context> jVar5) {
        this.authenticationManagerProvider = jVar;
        this.databaseProvider = jVar2;
        this.itineraryCacheDaoProvider = jVar3;
        this.guestDaoProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static CleanCacheInteractorImpl_Factory create(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<ItineraryDatabase> jVar2, tk0.j<ItineraryCacheDao> jVar3, tk0.j<GuestDao> jVar4, tk0.j<Context> jVar5) {
        return new CleanCacheInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CleanCacheInteractorImpl newInstance(com.disney.wdpro.httpclient.authentication.f fVar, ItineraryDatabase itineraryDatabase, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, Context context) {
        return new CleanCacheInteractorImpl(fVar, itineraryDatabase, itineraryCacheDao, guestDao, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CleanCacheInteractorImpl m1get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ItineraryDatabase) this.databaseProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (GuestDao) this.guestDaoProvider.get(), (Context) this.contextProvider.get());
    }
}
