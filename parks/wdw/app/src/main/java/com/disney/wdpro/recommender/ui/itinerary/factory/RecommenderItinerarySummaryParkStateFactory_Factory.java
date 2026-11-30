package com.disney.wdpro.recommender.ui.itinerary.factory;

import jm0.e;

/* JADX INFO: loaded from: classes26.dex */
public final class RecommenderItinerarySummaryParkStateFactory_Factory implements e<RecommenderItinerarySummaryParkStateFactory> {

    private static final class InstanceHolder {
        static final RecommenderItinerarySummaryParkStateFactory_Factory INSTANCE = new RecommenderItinerarySummaryParkStateFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderItinerarySummaryParkStateFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderItinerarySummaryParkStateFactory newInstance() {
        return new RecommenderItinerarySummaryParkStateFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItinerarySummaryParkStateFactory m56get() {
        return newInstance();
    }
}
