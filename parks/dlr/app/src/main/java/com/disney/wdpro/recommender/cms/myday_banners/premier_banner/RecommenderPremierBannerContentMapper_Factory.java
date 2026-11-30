package com.disney.wdpro.recommender.cms.myday_banners.premier_banner;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPremierBannerContentMapper_Factory implements e<RecommenderPremierBannerContentMapper> {

    private static final class InstanceHolder {
        static final RecommenderPremierBannerContentMapper_Factory INSTANCE = new RecommenderPremierBannerContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderPremierBannerContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderPremierBannerContentMapper newInstance() {
        return new RecommenderPremierBannerContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPremierBannerContentMapper m18get() {
        return newInstance();
    }
}
