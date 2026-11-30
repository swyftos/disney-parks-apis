package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class RecommenderItineraryItemFactory_Factory implements e<RecommenderItineraryItemFactory> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderItineraryEntitiesToItemsFactory> itineraryEntitiesToItemsFactoryProvider;
    private final j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;
    private final j<DineWalkUpListDataStorageManager> walkUpListDataStorageManagerProvider;

    private RecommenderItineraryItemFactory_Factory(j<DateTimeUtils> jVar, j<x> jVar2, j<RecommenderItineraryEntitiesToItemsFactory> jVar3, j<OppDataStorageManager> jVar4, j<DineWalkUpListDataStorageManager> jVar5, j<AuthenticationManager> jVar6, j<SharedPreferences> jVar7) {
        this.dateTimeUtilsProvider = jVar;
        this.timeProvider = jVar2;
        this.itineraryEntitiesToItemsFactoryProvider = jVar3;
        this.oppDataStorageManagerProvider = jVar4;
        this.walkUpListDataStorageManagerProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.sharedPreferencesProvider = jVar7;
    }

    public static RecommenderItineraryItemFactory_Factory create(j<DateTimeUtils> jVar, j<x> jVar2, j<RecommenderItineraryEntitiesToItemsFactory> jVar3, j<OppDataStorageManager> jVar4, j<DineWalkUpListDataStorageManager> jVar5, j<AuthenticationManager> jVar6, j<SharedPreferences> jVar7) {
        return new RecommenderItineraryItemFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static RecommenderItineraryItemFactory newInstance(DateTimeUtils dateTimeUtils, x xVar, RecommenderItineraryEntitiesToItemsFactory recommenderItineraryEntitiesToItemsFactory, OppDataStorageManager oppDataStorageManager, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, AuthenticationManager authenticationManager, SharedPreferences sharedPreferences) {
        return new RecommenderItineraryItemFactory(dateTimeUtils, xVar, recommenderItineraryEntitiesToItemsFactory, oppDataStorageManager, dineWalkUpListDataStorageManager, authenticationManager, sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItineraryItemFactory m55get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get(), (RecommenderItineraryEntitiesToItemsFactory) this.itineraryEntitiesToItemsFactoryProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get(), (DineWalkUpListDataStorageManager) this.walkUpListDataStorageManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
