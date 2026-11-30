package com.disney.wdpro.recommender.domain.home_banner.premier;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPremierPassHomeBannerServiceToDomainMapper_Factory implements e<RecommenderPremierPassHomeBannerServiceToDomainMapper> {

    private static final class InstanceHolder {
        static final RecommenderPremierPassHomeBannerServiceToDomainMapper_Factory INSTANCE = new RecommenderPremierPassHomeBannerServiceToDomainMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderPremierPassHomeBannerServiceToDomainMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderPremierPassHomeBannerServiceToDomainMapper newInstance() {
        return new RecommenderPremierPassHomeBannerServiceToDomainMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPremierPassHomeBannerServiceToDomainMapper m290get() {
        return newInstance();
    }
}
