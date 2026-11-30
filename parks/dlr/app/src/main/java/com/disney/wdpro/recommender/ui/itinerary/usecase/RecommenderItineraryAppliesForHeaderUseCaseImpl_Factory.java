package com.disney.wdpro.recommender.ui.itinerary.usecase;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderItineraryAppliesForHeaderUseCaseImpl_Factory implements e<RecommenderItineraryAppliesForHeaderUseCaseImpl> {

    private static final class InstanceHolder {
        static final RecommenderItineraryAppliesForHeaderUseCaseImpl_Factory INSTANCE = new RecommenderItineraryAppliesForHeaderUseCaseImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderItineraryAppliesForHeaderUseCaseImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderItineraryAppliesForHeaderUseCaseImpl newInstance() {
        return new RecommenderItineraryAppliesForHeaderUseCaseImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItineraryAppliesForHeaderUseCaseImpl m77get() {
        return newInstance();
    }
}
