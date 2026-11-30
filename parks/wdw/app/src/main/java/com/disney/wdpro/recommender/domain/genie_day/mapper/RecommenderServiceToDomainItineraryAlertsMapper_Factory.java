package com.disney.wdpro.recommender.domain.genie_day.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderServiceToDomainItineraryAlertsMapper_Factory implements e<RecommenderServiceToDomainItineraryAlertsMapper> {

    private static final class InstanceHolder {
        static final RecommenderServiceToDomainItineraryAlertsMapper_Factory INSTANCE = new RecommenderServiceToDomainItineraryAlertsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderServiceToDomainItineraryAlertsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderServiceToDomainItineraryAlertsMapper newInstance() {
        return new RecommenderServiceToDomainItineraryAlertsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainItineraryAlertsMapper m271get() {
        return newInstance();
    }
}
