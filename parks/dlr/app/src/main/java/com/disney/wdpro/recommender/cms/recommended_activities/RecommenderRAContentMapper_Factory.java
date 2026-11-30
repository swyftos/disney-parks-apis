package com.disney.wdpro.recommender.cms.recommended_activities;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderRAContentMapper_Factory implements e<RecommenderRAContentMapper> {

    private static final class InstanceHolder {
        static final RecommenderRAContentMapper_Factory INSTANCE = new RecommenderRAContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderRAContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderRAContentMapper newInstance() {
        return new RecommenderRAContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderRAContentMapper m32get() {
        return newInstance();
    }
}
