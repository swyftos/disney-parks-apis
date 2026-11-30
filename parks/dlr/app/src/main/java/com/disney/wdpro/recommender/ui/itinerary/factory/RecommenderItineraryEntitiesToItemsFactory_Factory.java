package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderItineraryEntitiesToItemsFactory_Factory implements e<RecommenderItineraryEntitiesToItemsFactory> {
    private final j<Context> contextProvider;
    private final j<IDateTimeUtils> dateTimeUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<MyPlansDashboardRepository> myPlansDashboardRepositoryProvider;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<GenieDayOrderInfoRepository> orderInfoRepositoryProvider;
    private final j<ResortCardManager> resortCardManagerProvider;
    private final j<x> timeProvider;

    private RecommenderItineraryEntitiesToItemsFactory_Factory(j<x> jVar, j<DestinationCode> jVar2, j<ResortCardManager> jVar3, j<MyPlansDashboardRepository> jVar4, j<Context> jVar5, j<IDateTimeUtils> jVar6, j<MyPlansRepository> jVar7, j<GenieDayOrderInfoRepository> jVar8) {
        this.timeProvider = jVar;
        this.destinationCodeProvider = jVar2;
        this.resortCardManagerProvider = jVar3;
        this.myPlansDashboardRepositoryProvider = jVar4;
        this.contextProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.myPlansRepositoryProvider = jVar7;
        this.orderInfoRepositoryProvider = jVar8;
    }

    public static RecommenderItineraryEntitiesToItemsFactory_Factory create(j<x> jVar, j<DestinationCode> jVar2, j<ResortCardManager> jVar3, j<MyPlansDashboardRepository> jVar4, j<Context> jVar5, j<IDateTimeUtils> jVar6, j<MyPlansRepository> jVar7, j<GenieDayOrderInfoRepository> jVar8) {
        return new RecommenderItineraryEntitiesToItemsFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static RecommenderItineraryEntitiesToItemsFactory newInstance(x xVar, DestinationCode destinationCode, ResortCardManager resortCardManager, MyPlansDashboardRepository myPlansDashboardRepository, Context context, IDateTimeUtils iDateTimeUtils, MyPlansRepository myPlansRepository, GenieDayOrderInfoRepository genieDayOrderInfoRepository) {
        return new RecommenderItineraryEntitiesToItemsFactory(xVar, destinationCode, resortCardManager, myPlansDashboardRepository, context, iDateTimeUtils, myPlansRepository, genieDayOrderInfoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItineraryEntitiesToItemsFactory m54get() {
        return newInstance((x) this.timeProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (ResortCardManager) this.resortCardManagerProvider.get(), (MyPlansDashboardRepository) this.myPlansDashboardRepositoryProvider.get(), (Context) this.contextProvider.get(), (IDateTimeUtils) this.dateTimeUtilsProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get(), (GenieDayOrderInfoRepository) this.orderInfoRepositoryProvider.get());
    }
}
