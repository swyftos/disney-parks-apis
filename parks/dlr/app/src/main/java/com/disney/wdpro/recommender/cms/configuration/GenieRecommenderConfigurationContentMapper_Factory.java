package com.disney.wdpro.recommender.cms.configuration;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class GenieRecommenderConfigurationContentMapper_Factory implements e<GenieRecommenderConfigurationContentMapper> {

    private static final class InstanceHolder {
        static final GenieRecommenderConfigurationContentMapper_Factory INSTANCE = new GenieRecommenderConfigurationContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static GenieRecommenderConfigurationContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GenieRecommenderConfigurationContentMapper newInstance() {
        return new GenieRecommenderConfigurationContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieRecommenderConfigurationContentMapper m2get() {
        return newInstance();
    }
}
