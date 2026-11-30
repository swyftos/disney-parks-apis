package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderItineraryToRecommenderItineraryMapper_Factory implements e<RecommenderItineraryToRecommenderItineraryMapper> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private RecommenderItineraryToRecommenderItineraryMapper_Factory(j<DateTimeUtils> jVar, j<x> jVar2, j<RecommenderThemer> jVar3) {
        this.dateTimeUtilsProvider = jVar;
        this.timeProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
    }

    public static RecommenderItineraryToRecommenderItineraryMapper_Factory create(j<DateTimeUtils> jVar, j<x> jVar2, j<RecommenderThemer> jVar3) {
        return new RecommenderItineraryToRecommenderItineraryMapper_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderItineraryToRecommenderItineraryMapper newInstance(DateTimeUtils dateTimeUtils, x xVar, RecommenderThemer recommenderThemer) {
        return new RecommenderItineraryToRecommenderItineraryMapper(dateTimeUtils, xVar, recommenderThemer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItineraryToRecommenderItineraryMapper m267get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
