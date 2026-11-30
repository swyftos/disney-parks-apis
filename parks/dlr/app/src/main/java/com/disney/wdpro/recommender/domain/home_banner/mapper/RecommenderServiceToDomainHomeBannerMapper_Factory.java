package com.disney.wdpro.recommender.domain.home_banner.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderServiceToDomainHomeBannerMapper_Factory implements e<RecommenderServiceToDomainHomeBannerMapper> {

    private static final class InstanceHolder {
        static final RecommenderServiceToDomainHomeBannerMapper_Factory INSTANCE = new RecommenderServiceToDomainHomeBannerMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderServiceToDomainHomeBannerMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderServiceToDomainHomeBannerMapper newInstance() {
        return new RecommenderServiceToDomainHomeBannerMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainHomeBannerMapper m287get() {
        return newInstance();
    }
}
