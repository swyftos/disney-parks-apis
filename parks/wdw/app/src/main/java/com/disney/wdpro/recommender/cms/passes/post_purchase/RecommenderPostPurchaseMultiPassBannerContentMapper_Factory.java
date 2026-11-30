package com.disney.wdpro.recommender.cms.passes.post_purchase;

import jm0.e;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderPostPurchaseMultiPassBannerContentMapper_Factory implements e<RecommenderPostPurchaseMultiPassBannerContentMapper> {

    private static final class InstanceHolder {
        static final RecommenderPostPurchaseMultiPassBannerContentMapper_Factory INSTANCE = new RecommenderPostPurchaseMultiPassBannerContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderPostPurchaseMultiPassBannerContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderPostPurchaseMultiPassBannerContentMapper newInstance() {
        return new RecommenderPostPurchaseMultiPassBannerContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchaseMultiPassBannerContentMapper m24get() {
        return newInstance();
    }
}
