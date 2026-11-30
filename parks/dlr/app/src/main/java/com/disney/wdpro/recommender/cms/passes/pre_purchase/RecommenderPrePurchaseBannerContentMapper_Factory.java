package com.disney.wdpro.recommender.cms.passes.pre_purchase;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPrePurchaseBannerContentMapper_Factory implements e<RecommenderPrePurchaseBannerContentMapper> {

    private static final class InstanceHolder {
        static final RecommenderPrePurchaseBannerContentMapper_Factory INSTANCE = new RecommenderPrePurchaseBannerContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderPrePurchaseBannerContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderPrePurchaseBannerContentMapper newInstance() {
        return new RecommenderPrePurchaseBannerContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPrePurchaseBannerContentMapper m27get() {
        return newInstance();
    }
}
