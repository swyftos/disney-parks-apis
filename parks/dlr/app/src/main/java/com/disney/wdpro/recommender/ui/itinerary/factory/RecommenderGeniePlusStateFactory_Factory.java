package com.disney.wdpro.recommender.ui.itinerary.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderGeniePlusStateFactory_Factory implements e<RecommenderGeniePlusStateFactory> {

    private static final class InstanceHolder {
        static final RecommenderGeniePlusStateFactory_Factory INSTANCE = new RecommenderGeniePlusStateFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderGeniePlusStateFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderGeniePlusStateFactory newInstance() {
        return new RecommenderGeniePlusStateFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGeniePlusStateFactory m53get() {
        return newInstance();
    }
}
