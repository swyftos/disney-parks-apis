package com.disney.wdpro.recommender.ui.itinerary.temp;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderTempItineraryResponsePublisherImpl_Factory implements e<RecommenderTempItineraryResponsePublisherImpl> {

    private static final class InstanceHolder {
        static final RecommenderTempItineraryResponsePublisherImpl_Factory INSTANCE = new RecommenderTempItineraryResponsePublisherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderTempItineraryResponsePublisherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderTempItineraryResponsePublisherImpl newInstance() {
        return new RecommenderTempItineraryResponsePublisherImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderTempItineraryResponsePublisherImpl m74get() {
        return newInstance();
    }
}
