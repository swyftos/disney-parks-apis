package com.disney.wdpro.recommender.domain.home_banner.premier;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderHomePremierBannerServiceToDomainMapper_Factory implements e<RecommenderHomePremierBannerServiceToDomainMapper> {

    private static final class InstanceHolder {
        static final RecommenderHomePremierBannerServiceToDomainMapper_Factory INSTANCE = new RecommenderHomePremierBannerServiceToDomainMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderHomePremierBannerServiceToDomainMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderHomePremierBannerServiceToDomainMapper newInstance() {
        return new RecommenderHomePremierBannerServiceToDomainMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHomePremierBannerServiceToDomainMapper m289get() {
        return newInstance();
    }
}
