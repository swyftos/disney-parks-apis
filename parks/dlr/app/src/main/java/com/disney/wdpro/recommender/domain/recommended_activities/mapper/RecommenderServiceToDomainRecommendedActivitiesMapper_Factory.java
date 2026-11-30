package com.disney.wdpro.recommender.domain.recommended_activities.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderServiceToDomainRecommendedActivitiesMapper_Factory implements e<RecommenderServiceToDomainRecommendedActivitiesMapper> {

    private static final class InstanceHolder {
        static final RecommenderServiceToDomainRecommendedActivitiesMapper_Factory INSTANCE = new RecommenderServiceToDomainRecommendedActivitiesMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderServiceToDomainRecommendedActivitiesMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderServiceToDomainRecommendedActivitiesMapper newInstance() {
        return new RecommenderServiceToDomainRecommendedActivitiesMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainRecommendedActivitiesMapper m312get() {
        return newInstance();
    }
}
