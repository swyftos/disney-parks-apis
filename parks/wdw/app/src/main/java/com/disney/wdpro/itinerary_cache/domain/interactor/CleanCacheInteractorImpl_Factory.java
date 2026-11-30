package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes5.dex */
public final class CleanCacheInteractorImpl_Factory implements jm0.e<CleanCacheInteractorImpl> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<ItineraryDatabase> databaseProvider;
    private final jm0.j<GuestDao> guestDaoProvider;
    private final jm0.j<ItineraryCacheDao> itineraryCacheDaoProvider;

    private CleanCacheInteractorImpl_Factory(jm0.j<AuthenticationManager> jVar, jm0.j<ItineraryDatabase> jVar2, jm0.j<ItineraryCacheDao> jVar3, jm0.j<GuestDao> jVar4, jm0.j<Context> jVar5) {
        this.authenticationManagerProvider = jVar;
        this.databaseProvider = jVar2;
        this.itineraryCacheDaoProvider = jVar3;
        this.guestDaoProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static CleanCacheInteractorImpl_Factory create(jm0.j<AuthenticationManager> jVar, jm0.j<ItineraryDatabase> jVar2, jm0.j<ItineraryCacheDao> jVar3, jm0.j<GuestDao> jVar4, jm0.j<Context> jVar5) {
        return new CleanCacheInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CleanCacheInteractorImpl newInstance(AuthenticationManager authenticationManager, ItineraryDatabase itineraryDatabase, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, Context context) {
        return new CleanCacheInteractorImpl(authenticationManager, itineraryDatabase, itineraryCacheDao, guestDao, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CleanCacheInteractorImpl m1get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (ItineraryDatabase) this.databaseProvider.get(), (ItineraryCacheDao) this.itineraryCacheDaoProvider.get(), (GuestDao) this.guestDaoProvider.get(), (Context) this.contextProvider.get());
    }
}
